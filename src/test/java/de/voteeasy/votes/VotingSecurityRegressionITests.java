package de.voteeasy.votes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.voteeasy.AbstractIT;
import de.voteeasy.gathering.Gathering;
import de.voteeasy.gathering.GatheringRepository;
import de.voteeasy.invitation.UserToken;
import de.voteeasy.participation.Participation;
import de.voteeasy.participation.ParticipationRepository;
import de.voteeasy.settings.tenant.Setting;
import de.voteeasy.settings.tenant.SettingType;
import de.voteeasy.tenant.Tenant;
import de.voteeasy.tenant.TenantRepository;
import de.voteeasy.user.ApplicationUser;
import de.voteeasy.user.Role;
import de.voteeasy.user.RoleRepository;
import de.voteeasy.user.User;
import de.voteeasy.user.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.servlet.http.Cookie;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.transaction.TestTransaction;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

/**
 * Exercises real authentication, controllers, services and PostgreSQL, without mocked
 * collaborators.
 */
@Transactional
class VotingSecurityRegressionITests extends AbstractIT {

  private static final String PASSWORD = "integrationPassword";
  private static final String PROPOSAL_NAME = "Private integration proposal";

  @Autowired private MockMvc mvc;
  @Autowired private JdbcTemplate jdbc;
  @Autowired private VoteService voteService;
  @Autowired private EntityManager entityManager;
  @Autowired private TenantRepository tenants;
  @Autowired private UserRepository users;
  @Autowired private RoleRepository roles;
  @Autowired private GatheringRepository gatherings;
  @Autowired private VoteProposalRepository proposals;
  @Autowired private OptionRepository options;
  @Autowired private VoteRepository votes;
  @Autowired private ParticipationRepository participations;

  private Tenant owner;
  private User voter;
  private User ownerAdmin;
  private User foreignAdmin;
  private User supervisor;
  private Gathering meeting;
  private VoteProposal proposal;
  private Option yes;

  @BeforeEach
  void createIsolatedFixtures() {
    String suffix = UUID.randomUUID().toString();
    owner = tenants.save(new Tenant("owner-" + suffix));
    Tenant visitor = tenants.save(new Tenant("visitor-" + suffix));
    Tenant management = tenants.save(new Tenant("management-" + suffix));
    voter = createUser(owner, "voter", "USER");
    ownerAdmin = createUser(owner, "owner-admin", "USER", "ADMIN");
    foreignAdmin = createUser(visitor, "foreign-admin", "USER", "ADMIN");
    supervisor = createUser(management, "supervisor", "USER", "ADMIN", "TENANT_ADMIN");
    meeting = gatherings.save(new Gathering("Private integration meeting", owner, ownerAdmin));
    proposal =
        proposals.save(VoteProposal.builder().name(PROPOSAL_NAME).gathering(meeting).build());
    yes = options.save(new Option("Ja", proposal));
    proposal.getOptions().add(yes);
    meeting.getVoteProposals().add(proposal);
    participations.save(new Participation(voter, meeting));
    entityManager.flush();
    entityManager.clear();
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void threePartLoginPersistsAcrossRequestsAndLogoutInvalidatesTheSession(boolean admin)
      throws Exception {
    MockHttpSession session = login(admin ? ownerAdmin : voter);
    mvc.perform(get("/gatherings/").session(session)).andExpect(status().isOk());
    mvc.perform(get("/gatherings/").session(session)).andExpect(status().isOk());
    mvc.perform(get("/logout").session(session))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login?success"));
    assertThat(session.isInvalid()).isTrue();
    mvc.perform(get("/gatherings/"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login"));
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void rememberMeRestoresTheCorrectOrganisationAndLogoutClearsTheCookie(boolean admin)
      throws Exception {
    User user = admin ? ownerAdmin : voter;
    createUser(foreignAdmin.getOrganisation(), user.getUserName(), "USER");
    Cookie cookie = rememberCookie(user);
    assertThat(cookie.getMaxAge()).isEqualTo(20_000);
    assertThat(cookie.isHttpOnly()).isTrue();
    MvcResult restored =
        mvc.perform(get("/gatherings/").cookie(cookie))
            .andExpect(status().isOk())
            .andExpect(authenticated().withUsername(user.getUserName()))
            .andExpect(
                authenticated()
                    .withAuthentication(
                        authentication -> {
                          ApplicationUser principal =
                              (ApplicationUser) authentication.getPrincipal();
                          assertThat(principal.getTenant().getTenantId()).isEqualTo(owner.getId());
                          assertThat(
                                  principal.getAuthorities().stream()
                                      .anyMatch(role -> role.getAuthority().equals("ROLE_ADMIN")))
                              .isEqualTo(admin);
                        }))
            .andReturn();
    MockHttpSession session = (MockHttpSession) restored.getRequest().getSession(false);
    MvcResult loggedOut =
        mvc.perform(get("/logout").session(session).cookie(cookie))
            .andExpect(redirectedUrl("/login?success"))
            .andReturn();
    assertThat(loggedOut.getResponse().getCookie("remember-me").getMaxAge()).isZero();
    assertThat(session.isInvalid()).isTrue();
  }

  @Test
  void loginWithoutRememberMeDoesNotIssueAPersistentCookie() throws Exception {
    MvcResult result =
        mvc.perform(
                post("/login")
                    .param("organisation", owner.getName())
                    .param("username", voter.getUserName())
                    .param("password", PASSWORD))
            .andExpect(redirectedUrl("/"))
            .andReturn();
    assertThat(result.getResponse().getCookie("remember-me")).isNull();
    mvc.perform(get("/gatherings/"))
        .andExpect(redirectedUrl("/login"))
        .andExpect(unauthenticated());
  }

  @Test
  void manipulatedRememberMeCookieCannotRestoreAuthentication() throws Exception {
    Cookie cookie = rememberCookie(voter);
    cookie.setValue(cookie.getValue().substring(0, cookie.getValue().length() / 2));
    mvc.perform(get("/gatherings/").cookie(cookie))
        .andExpect(redirectedUrl("/login"))
        .andExpect(unauthenticated());
  }

  @Test
  void rememberMeCannotRestoreADeactivatedOrganisation() throws Exception {
    Cookie cookie = rememberCookie(voter);
    owner.setEnabled(false);
    tenants.saveAndFlush(owner);
    mvc.perform(get("/gatherings/").cookie(cookie))
        .andExpect(redirectedUrl("/login"))
        .andExpect(unauthenticated());
  }

  private Cookie rememberCookie(User user) throws Exception {
    MvcResult login =
        mvc.perform(
                post("/login")
                    .param("organisation", user.getOrganisation().getName())
                    .param("username", user.getUserName())
                    .param("password", PASSWORD)
                    .param("remember-me", "on"))
            .andExpect(redirectedUrl("/"))
            .andReturn();
    Cookie cookie = login.getResponse().getCookie("remember-me");
    assertThat(cookie != null).as("Remember-me cookie was issued").isTrue();
    return cookie;
  }

  @Test
  void validCredentialsWithoutAnOrganisationCannotEstablishAuthentication() throws Exception {
    MvcResult result =
        mvc.perform(
                post("/login").param("username", voter.getUserName()).param("password", PASSWORD))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login?error"))
            .andReturn();
    MockHttpSession session = (MockHttpSession) result.getRequest().getSession(false);
    assertThat(session).isNotNull();
    mvc.perform(get("/gatherings/").session(session))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/login"));
  }

  @Test
  void votingLinkIsVisibleOnlyWhileVotingIsOpen() throws Exception {
    MockHttpSession session = login(voter);
    String link = "href=\"/votings/vote/" + proposal.getId() + "\"";
    assertThat(proposalPage(session)).doesNotContain(link);

    startProposal();
    assertThat(proposalPage(session)).contains(link);

    VoteProposal stored = proposals.findById(proposal.getId()).orElseThrow();
    stored.setStoppedAt(System.currentTimeMillis());
    proposals.saveAndFlush(stored);
    entityManager.clear();
    assertThat(proposalPage(session)).doesNotContain(link);
  }

  @Test
  void directSubmissionBeforeStartingMustNotPersistAVoteEvenThoughTheUiHidesTheLink()
      throws Exception {
    MockHttpSession session = login(voter);
    assertThat(proposalPage(session))
        .doesNotContain("href=\"/votings/vote/" + proposal.getId() + "\"");

    // Deliberately bypass the UI: hiding a link does not protect the HTTP endpoint.
    submitVote(session);
    entityManager.flush();
    entityManager.clear();
    assertThat(votes.findByProposal(proposals.findById(proposal.getId()).orElseThrow()))
        .as("a proposal which has not started must not accept direct submissions")
        .isEmpty();
  }

  @ParameterizedTest
  @ValueSource(strings = {"notStarted", "closed", "disabled"})
  void unavailableVotingFormsAreNotServedEvenToAnExistingSession(String state) throws Exception {
    MockHttpSession session = login(voter);
    VoteProposal stored = proposals.findById(proposal.getId()).orElseThrow();
    if (!state.equals("notStarted")) {
      stored.setStartedAt(System.currentTimeMillis() - 1_000);
    }
    if (state.equals("closed")) {
      stored.setStoppedAt(System.currentTimeMillis());
    }
    if (state.equals("disabled")) {
      tenants.findById(owner.getId()).orElseThrow().setEnabled(false);
    }
    entityManager.flush();
    entityManager.clear();
    mvc.perform(get("/votings/vote/" + proposal.getId()).session(session))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/gatherings/"));
  }

  @ParameterizedTest
  @ValueSource(strings = {"de", "en"})
  void resultOverviewExplainsWhyCastVotesAreHiddenUntilClosing(String language) throws Exception {
    startProposal();
    persistVote();
    MockHttpSession regularSession = login(voter);
    String resultsPath = "/results/" + meeting.getId();
    String before =
        mvc.perform(get(resultsPath).param("lang", language).session(regularSession))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString(StandardCharsets.UTF_8);
    String emptyText =
        language.equals("de")
            ? "Momentan sind keine Abstimmungsergebnisse zur Anzeige verfügbar."
            : "There are currently no voting results available to display.";
    String visibilityHint =
        language.equals("de")
            ? "Abgegebene Stimmen werden in dieser Übersicht erst angezeigt, wenn die jeweilige Abstimmung beendet wurde."
            : "Votes are only shown in this overview once voting on the respective proposal has ended.";
    assertThat(Jsoup.parse(before).select("[data-cy=no-results]").text())
        .contains(emptyText, visibilityHint);
    assertThat(Jsoup.parse(before).select("tr.table-warning")).isEmpty();
    assertThat(before).doesNotContain(PROPOSAL_NAME);

    mvc.perform(get("/votings/proposals/endVoting/" + proposal.getId()).session(login(ownerAdmin)))
        .andExpect(status().is3xxRedirection());
    String after =
        mvc.perform(get(resultsPath).param("lang", language).session(regularSession))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString(StandardCharsets.UTF_8);
    assertThat(Jsoup.parse(after).select("[data-cy=no-results]")).isEmpty();
    assertThat(Jsoup.parse(after).select("tr.table-warning")).hasSize(1);
    assertThat(after).contains(PROPOSAL_NAME).doesNotContain(emptyText, visibilityHint);
  }

  @Test
  void anAuthenticatedParticipantCanVoteAfterStarting() throws Exception {
    startProposal();
    submitVote(login(voter));
    entityManager.flush();
    entityManager.clear();
    assertThat(votes.findByProposal(proposals.findById(proposal.getId()).orElseThrow()))
        .singleElement()
        .satisfies(
            vote -> {
              assertThat(vote.getVoter().getId()).isEqualTo(voter.getId());
              assertThat(vote.getChosenOptions()).extracting(Option::getName).containsExactly("Ja");
            });
  }

  @Test
  void deactivationMustPreventAnAlreadyAuthenticatedParticipantFromVoting() throws Exception {
    startProposal();
    MockHttpSession existingSession = login(voter);
    mvc.perform(get("/votings/vote/" + proposal.getId()).session(existingSession))
        .andExpect(status().isOk());

    mvc.perform(
            post("/settings/tenant/toggle/" + owner.getId())
                .with(csrf())
                .session(login(supervisor)))
        .andExpect(status().is3xxRedirection());
    entityManager.flush();
    entityManager.clear();
    assertThat(tenants.findById(owner.getId()).orElseThrow().isEnabled()).isFalse();
    // A fresh login is correctly refused; the regression concerns the existing session only.
    mvc.perform(
            post("/login")
                .param("organisation", owner.getName())
                .param("username", voter.getUserName())
                .param("password", PASSWORD))
        .andExpect(redirectedUrl("/login?error"));

    submitVote(existingSession);
    entityManager.flush();
    entityManager.clear();
    assertThat(votes.findByProposal(proposals.findById(proposal.getId()).orElseThrow()))
        .as("deactivation must also revoke voting permission in an existing session")
        .isEmpty();
  }

  @Test
  void aForeignAdministratorMustNotSeeProposalOrVoterDetails() throws Exception {
    startProposal();
    persistVote();
    String body =
        mvc.perform(get("/votes/proposal/" + proposal.getId()).session(login(foreignAdmin)))
            .andReturn()
            .getResponse()
            .getContentAsString(StandardCharsets.UTF_8);
    assertThat(body).doesNotContain(PROPOSAL_NAME, voter.getFullName(), meeting.getName());
  }

  @Test
  void aForeignAdministratorMustNotDeleteAProposalOrItsVotes() throws Exception {
    startProposal();
    UUID voteId = persistVote().getId();
    mvc.perform(
        post("/votings/proposals/delete/" + proposal.getId())
            .with(csrf())
            .session(login(foreignAdmin)));
    entityManager.flush();
    entityManager.clear();
    assertThat(proposals.findById(proposal.getId()))
        .as("foreign proposal must survive")
        .isPresent();
    assertThat(votes.findById(voteId)).as("foreign vote must survive").isPresent();
  }

  @Test
  void theOwningAdministratorCanReadAndDeleteTheProposalAndItsVotes() throws Exception {
    startProposal();
    UUID voteId = persistVote().getId();
    MockHttpSession session = login(ownerAdmin);
    String body =
        mvc.perform(get("/votes/proposal/" + proposal.getId()).session(session))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString(StandardCharsets.UTF_8);
    assertThat(body).contains(PROPOSAL_NAME, voter.getFullName());

    mvc.perform(post("/votings/proposals/delete/" + proposal.getId()).with(csrf()).session(session))
        .andExpect(status().is3xxRedirection());
    entityManager.flush();
    entityManager.clear();
    assertThat(proposals.findById(proposal.getId())).isEmpty();
    assertThat(votes.findById(voteId)).isEmpty();
  }

  @Test
  @WithMockUser(roles = {"USER", "ADMIN"})
  void organisationAdministratorsCannotUseThePrivilegedDeletionService() {
    assertThatThrownBy(() -> voteService.deleteProposalByIdAsTenantAdmin(proposal.getId()))
        .isInstanceOf(AccessDeniedException.class);
    assertThat(proposals.existsById(proposal.getId())).isTrue();
  }

  @ParameterizedTest
  @ValueSource(
      strings = {
        "proposal",
        "meeting",
        "organisation",
        "disabledOrganisation",
        "proposalRollback",
        "meetingRollback",
        "organisationRollback"
      })
  void authorisedDeletionCommitsWithMultipleVotes(String target) throws Exception {
    startProposal();
    UUID voteId = persistVote().getId();
    UUID ownerId = owner.getId();
    UUID visitorId = foreignAdmin.getOrganisation().getId();
    UUID managementId = supervisor.getOrganisation().getId();
    options.save(new Option("Nein", proposals.findById(proposal.getId()).orElseThrow()));
    User secondVoter = createUser(owner, "second-voter", "USER");
    Vote secondVote = new Vote();
    secondVote.setVoter(secondVoter);
    secondVote.setProposal(proposals.findById(proposal.getId()).orElseThrow());
    secondVote.setChosenOptions(Set.of(options.findById(yes.getId()).orElseThrow()));
    votes.saveAndFlush(secondVote);
    VoteProposal sibling =
        proposals.save(
            VoteProposal.builder()
                .name("Unrelated proposal")
                .gathering(gatherings.findById(meeting.getId()).orElseThrow())
                .build());
    Option siblingOption = options.save(new Option("Keep this option", sibling));
    Vote siblingVote = new Vote();
    siblingVote.setVoter(users.findById(voter.getId()).orElseThrow());
    siblingVote.setProposal(sibling);
    siblingVote.setChosenOptions(Set.of(siblingOption));
    votes.saveAndFlush(siblingVote);
    Gathering otherMeeting = gatherings.save(new Gathering("Another meeting", owner, ownerAdmin));
    VoteProposal otherProposal =
        proposals.save(
            VoteProposal.builder()
                .name("Another meeting proposal")
                .gathering(otherMeeting)
                .build());
    Option otherOption = options.save(new Option("Another choice", otherProposal));
    Vote otherVote = new Vote();
    otherVote.setVoter(users.findById(voter.getId()).orElseThrow());
    otherVote.setProposal(otherProposal);
    otherVote.setChosenOptions(Set.of(otherOption));
    votes.saveAndFlush(otherVote);
    participations.save(
        new Participation(users.findById(voter.getId()).orElseThrow(), otherMeeting));
    Gathering foreignMeeting =
        gatherings.save(
            new Gathering("Foreign meeting", foreignAdmin.getOrganisation(), foreignAdmin));
    VoteProposal foreignProposal =
        proposals.save(
            VoteProposal.builder().name("Foreign proposal").gathering(foreignMeeting).build());
    Option foreignOption = options.save(new Option("Foreign choice", foreignProposal));
    Vote foreignVote = new Vote();
    foreignVote.setVoter(foreignAdmin);
    foreignVote.setProposal(foreignProposal);
    foreignVote.setChosenOptions(Set.of(foreignOption));
    votes.saveAndFlush(foreignVote);
    entityManager.persist(
        UserToken.builder().token(UUID.randomUUID().toString()).organisation(owner).build());
    entityManager.persist(
        UserToken.builder()
            .token(UUID.randomUUID().toString())
            .organisation(owner)
            .redeemedAt(1L)
            .build());
    entityManager.persist(
        Setting.builder()
            .key("deletion.setting")
            .value("kept unless organisation removed")
            .type(SettingType.ALPHANUMERIC)
            .tenant(owner)
            .createdBy(ownerAdmin)
            .build());
    if (target.equals("disabledOrganisation")) {
      Tenant storedOwner = tenants.findById(ownerId).orElseThrow();
      storedOwner.setEnabled(false);
    }
    TestTransaction.flagForCommit();
    TestTransaction.end();
    boolean rollback = target.endsWith("Rollback");
    String operation =
        target.replace("Rollback", "").replace("disabledOrganisation", "organisation");
    String trigger = "test_delete_failure_" + UUID.randomUUID().toString().replace("-", "");
    Map<String, List<Map<String, Object>>> before = snapshot(ownerId);
    Map<String, List<Map<String, Object>>> foreignBefore = snapshot(visitorId);
    try {
      if (rollback) {
        // The first proposal's votes are flushed before this database failure. The HTTP transaction
        // must restore them.
        UUID blocked = operation.equals("proposal") ? proposal.getId() : sibling.getId();
        jdbc.execute(
            "create function "
                + trigger
                + "() returns trigger language plpgsql as $$ begin "
                + "if OLD.id = '"
                + blocked
                + "'::uuid then raise exception 'injected deletion failure'; end if; return OLD; end $$");
        jdbc.execute(
            "create trigger "
                + trigger
                + " before delete on vote_proposal for each row execute function "
                + trigger
                + "()");
      }
      MockHttpSession session = login(operation.equals("organisation") ? supervisor : ownerAdmin);
      String path =
          switch (operation) {
            case "proposal" -> "/votings/proposals/delete/" + proposal.getId();
            case "meeting" -> "/gatherings/delete/" + meeting.getId();
            default -> "/settings/tenant/delete/" + ownerId;
          };
      if (rollback) {
        assertThatThrownBy(() -> mvc.perform(post(path).with(csrf()).session(session)))
            .hasStackTraceContaining("injected deletion failure");
        assertThat(snapshot(ownerId))
            .as("all fixture rows and links restored after rollback")
            .isEqualTo(before);
        assertThat(snapshot(visitorId))
            .as("foreign data unaffected by rollback")
            .isEqualTo(foreignBefore);
        return;
      }
      mvc.perform(post(path).with(csrf()).session(session)).andExpect(status().is3xxRedirection());
      assertThat(proposals.findById(proposal.getId())).isEmpty();
      assertThat(votes.findById(voteId)).isEmpty();
      assertThat(gatherings.existsById(meeting.getId())).isEqualTo(target.equals("proposal"));
      assertThat(tenants.existsById(visitorId)).isTrue();
      assertThat(users.existsById(foreignAdmin.getId())).isTrue();
      assertThat(snapshot(visitorId))
          .as("foreign meeting, proposal, options and votes preserved")
          .isEqualTo(foreignBefore);
      assertThat(proposals.existsById(sibling.getId())).isEqualTo(target.equals("proposal"));
      assertThat(votes.existsById(siblingVote.getId())).isEqualTo(target.equals("proposal"));
      assertThat(gatherings.existsById(otherMeeting.getId()))
          .isEqualTo(!operation.equals("organisation"));
      assertThat(proposals.existsById(otherProposal.getId()))
          .isEqualTo(!operation.equals("organisation"));
      assertThat(votes.existsById(otherVote.getId())).isEqualTo(!operation.equals("organisation"));
      Map<String, List<Map<String, Object>>> after = snapshot(ownerId);
      int remainingChoices = operation.equals("proposal") ? 2 : operation.equals("meeting") ? 1 : 0;
      for (String table : List.of("options", "votes", "choices")) {
        assertThat(after.get(table))
            .as("remaining %s after deletion", table)
            .hasSize(remainingChoices);
      }
      assertThat(after.get("participations"))
          .hasSize(operation.equals("proposal") ? 2 : operation.equals("meeting") ? 1 : 0);
      if (operation.equals("organisation")) {
        after.forEach(
            (table, rows) ->
                assertThat(rows).as("removed organisation rows in %s", table).isEmpty());
      } else {
        for (String table : List.of("users", "roles", "tokens", "settings", "tenant")) {
          assertThat(after.get(table))
              .as("unrelated %s preserved", table)
              .isEqualTo(before.get(table));
        }
      }
    } finally {
      jdbc.execute("drop trigger if exists " + trigger + " on vote_proposal");
      jdbc.execute("drop function if exists " + trigger + "()");
      cleanupCommittedFixtures(ownerId, visitorId, managementId);
    }
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void removingAnUnusedOptionMustNotRemoveItsProposalOrOtherOptions(boolean hasVotes) {
    if (hasVotes) {
      persistVote();
    }
    Option unused =
        options.saveAndFlush(
            new Option("Unused choice", proposals.findById(proposal.getId()).orElseThrow()));
    UUID ownerId = owner.getId();
    UUID visitorId = foreignAdmin.getOrganisation().getId();
    UUID managementId = supervisor.getOrganisation().getId();
    TestTransaction.flagForCommit();
    TestTransaction.end();
    try {
      assertThatCode(() -> options.deleteById(unused.getId())).doesNotThrowAnyException();
      assertThat(options.existsById(unused.getId())).isFalse();
      assertThat(proposals.existsById(proposal.getId()))
          .as("deleting a child must not remove its parent")
          .isTrue();
      assertThat(options.existsById(yes.getId())).as("sibling option must survive").isTrue();
      assertThat(gatherings.existsById(meeting.getId())).isTrue();
      assertThat(snapshot(ownerId).get("votes")).hasSize(hasVotes ? 1 : 0);
    } finally {
      cleanupCommittedFixtures(ownerId, visitorId, managementId);
    }
  }

  @Test
  void removingAnOptionAlreadyChosenByAVoteMustRollBackWithoutDeletingItsProposal() {
    persistVote();
    UUID ownerId = owner.getId();
    UUID visitorId = foreignAdmin.getOrganisation().getId();
    UUID managementId = supervisor.getOrganisation().getId();
    TestTransaction.flagForCommit();
    TestTransaction.end();
    Map<String, List<Map<String, Object>>> before = snapshot(ownerId);
    try {
      assertThatThrownBy(() -> options.deleteById(yes.getId()))
          .isInstanceOf(DataIntegrityViolationException.class);
      assertThat(snapshot(ownerId))
          .as("a rejected option deletion must leave all data intact")
          .isEqualTo(before);
    } finally {
      cleanupCommittedFixtures(ownerId, visitorId, managementId);
    }
  }

  private void cleanupCommittedFixtures(UUID... tenantIds) {
    // Delete only these tests' UUID-scoped committed fixtures, even after a failure.
    for (UUID tenantId : tenantIds) {
      jdbc.update(
          "delete from vote_chosen_options where vote_id in (select v.id from vote v join vote_proposal p on p.id=v.proposal_id join gathering g on g.id=p.gathering_id where g.organisation_id=?)",
          tenantId);
      jdbc.update(
          "delete from vote where proposal_id in (select p.id from vote_proposal p join gathering g on g.id=p.gathering_id where g.organisation_id=?)",
          tenantId);
      jdbc.update(
          "delete from option where vote_proposal_id in (select p.id from vote_proposal p join gathering g on g.id=p.gathering_id where g.organisation_id=?)",
          tenantId);
      jdbc.update(
          "delete from vote_proposal where gathering_id in (select id from gathering where organisation_id=?)",
          tenantId);
      jdbc.update(
          "delete from participation where event_id in (select id from gathering where organisation_id=?)",
          tenantId);
      jdbc.update("delete from gathering where organisation_id=?", tenantId);
      jdbc.update("delete from user_token where tenant_name=?", tenantId);
      jdbc.update("delete from setting where tenant_id=?", tenantId);
      jdbc.update(
          "delete from users_roles where user_id in (select id from public.user where tenant_name=?)",
          tenantId);
      jdbc.update("delete from public.user where tenant_name=?", tenantId);
      jdbc.update("delete from tenant where id=?", tenantId);
    }
  }

  private Map<String, List<Map<String, Object>>> snapshot(UUID tenantId) {
    Map<String, String> conditions = new LinkedHashMap<>();
    conditions.put("tenant", "select * from tenant where id=? order by id");
    conditions.put("users", "select * from public.user where tenant_name=? order by id");
    conditions.put(
        "roles",
        "select * from users_roles where user_id in (select id from public.user where tenant_name=?) order by user_id,role_id");
    conditions.put("tokens", "select * from user_token where tenant_name=? order by id");
    conditions.put("settings", "select * from setting where tenant_id=? order by id");
    conditions.put("meetings", "select * from gathering where organisation_id=? order by id");
    conditions.put(
        "participations",
        "select * from participation where event_id in (select id from gathering where organisation_id=?) order by id");
    String ownedProposals =
        "select p.id from vote_proposal p join gathering g on g.id=p.gathering_id where g.organisation_id=?";
    conditions.put(
        "proposals",
        "select * from vote_proposal where id in (" + ownedProposals + ") order by id");
    conditions.put(
        "options",
        "select * from option where vote_proposal_id in (" + ownedProposals + ") order by id");
    conditions.put(
        "votes", "select * from vote where proposal_id in (" + ownedProposals + ") order by id");
    conditions.put(
        "choices",
        "select * from vote_chosen_options where vote_id in (select id from vote where proposal_id in ("
            + ownedProposals
            + ")) order by vote_id,chosen_options_id");
    Map<String, List<Map<String, Object>>> rows = new LinkedHashMap<>();
    conditions.forEach((name, sql) -> rows.put(name, jdbc.queryForList(sql, tenantId)));
    return rows;
  }

  @ParameterizedTest
  @ValueSource(strings = {"startVoting", "endVoting"})
  void aForeignAdministratorMustNotChangeVotingState(String action) throws Exception {
    if (action.equals("endVoting")) {
      startProposal();
    }
    Long originalStart = proposals.findById(proposal.getId()).orElseThrow().getStartedAt();
    mvc.perform(
        get("/votings/proposals/" + action + "/" + proposal.getId()).session(login(foreignAdmin)));
    entityManager.flush();
    entityManager.clear();
    VoteProposal stored = proposals.findById(proposal.getId()).orElseThrow();
    assertThat(stored.getStartedAt())
        .as("foreign start must not change the timestamp")
        .isEqualTo(originalStart);
    assertThat(stored.getStoppedAt()).as("foreign end must not close the proposal").isNull();
  }

  private User createUser(Tenant tenant, String username, String... roleNames) {
    return users.save(
        User.builder()
            .userName(username)
            .fullName("Integration " + username)
            .organisation(tenant)
            .passwordHash(
                PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(PASSWORD))
            .roles(
                Arrays.stream(roleNames)
                    .map(
                        name ->
                            roles
                                .findByName("ROLE_" + name)
                                .orElseGet(() -> roles.save(new Role("ROLE_" + name))))
                    .toList())
            .build());
  }

  private MockHttpSession login(User user) throws Exception {
    MvcResult result =
        mvc.perform(
                post("/login")
                    .param("organisation", user.getOrganisation().getName())
                    .param("username", user.getUserName())
                    .param("password", PASSWORD))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/"))
            .andReturn();
    MockHttpSession session = (MockHttpSession) result.getRequest().getSession(false);
    assertThat(session).as("successful authentication creates a session").isNotNull();
    return session;
  }

  private String proposalPage(MockHttpSession session) throws Exception {
    return mvc.perform(get("/votings/proposals/" + meeting.getId()).session(session))
        .andExpect(status().isOk())
        .andReturn()
        .getResponse()
        .getContentAsString(StandardCharsets.UTF_8);
  }

  private void startProposal() {
    VoteProposal stored = proposals.findById(proposal.getId()).orElseThrow();
    stored.setStartedAt(System.currentTimeMillis() - 1_000);
    proposals.saveAndFlush(stored);
    entityManager.clear();
  }

  private void submitVote(MockHttpSession session) throws Exception {
    MvcResult result =
        mvc.perform(
                post("/votings/vote/dovote")
                    .with(csrf())
                    .session(session)
                    .param("voteProposalId", proposal.getId().toString())
                    .param("selectedOptions", "Ja"))
            .andReturn();
    // Rejection may be a redirect, a validation page or a client error, but never a server failure.
    assertThat(result.getResponse().getStatus()).isBetween(200, 499);
  }

  private Vote persistVote() {
    Vote vote = new Vote();
    vote.setProposal(proposals.findById(proposal.getId()).orElseThrow());
    vote.setVoter(users.findById(voter.getId()).orElseThrow());
    vote.setChosenOptions(Set.of(options.findById(yes.getId()).orElseThrow()));
    return votes.saveAndFlush(vote);
  }
}
