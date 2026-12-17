package de.voteeasy;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import de.voteeasy.gathering.Gathering;
import de.voteeasy.invitation.UserToken;
import de.voteeasy.participation.Participation;
import de.voteeasy.settings.tenant.Setting;
import de.voteeasy.settings.tenant.SettingType;
import de.voteeasy.tenant.Tenant;
import de.voteeasy.user.User;
import de.voteeasy.votes.Vote;
import de.voteeasy.votes.VoteProposal;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.metamodel.Attribute;
import java.util.UUID;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

@Transactional
class EntityRelationshipITests extends AbstractIT {
  @Autowired private EntityManager entityManager;

  static Stream<Arguments> sharedReferences() {
    return Stream.of(
        Arguments.of(User.class, "organisation"),
        Arguments.of(Gathering.class, "organisation"),
        Arguments.of(Gathering.class, "startedBy"),
        Arguments.of(Participation.class, "owner"),
        Arguments.of(Participation.class, "event"),
        Arguments.of(UserToken.class, "organisation"),
        Arguments.of(Setting.class, "createdBy"),
        Arguments.of(Setting.class, "tenant"),
        Arguments.of(Vote.class, "voter"),
        Arguments.of(Vote.class, "proposal"));
  }

  @ParameterizedTest(name = "{0}.{1} permits a shared target")
  @MethodSource("sharedReferences")
  void sharedReferencesAreMappedAsManyToOne(Class<?> entity, String attribute) {
    // Persistence alone would not detect an incorrect annotation against a Liquibase-managed
    // schema.
    assertThat(
            entityManager
                .getMetamodel()
                .entity(entity)
                .getSingularAttribute(attribute)
                .getPersistentAttributeType())
        .isEqualTo(Attribute.PersistentAttributeType.MANY_TO_ONE);
  }

  @Test
  void multipleRecordsCanReferenceTheSameOrganisationUserMeetingAndProposal() {
    Tenant organisation = persist(new Tenant("relationships-" + UUID.randomUUID()));
    User alice = persist(new User("alice", "Alice", "unused-test-hash", organisation));
    User bob = persist(new User("bob", "Bob", "unused-test-hash", organisation));
    Gathering first = persist(new Gathering("First meeting", organisation, alice));
    Gathering second = persist(new Gathering("Second meeting", organisation, alice));
    VoteProposal firstProposal =
        persist(VoteProposal.builder().name("First proposal").gathering(first).build());
    VoteProposal secondProposal =
        persist(VoteProposal.builder().name("Second proposal").gathering(second).build());

    Participation ended = new Participation(alice, first);
    ended.setStoppedAt(System.currentTimeMillis());
    persist(ended);
    persist(new Participation(alice, first));
    persist(new Participation(bob, first));
    persist(new Participation(alice, second));
    persist(
        UserToken.builder().token(UUID.randomUUID().toString()).organisation(organisation).build());
    persist(
        UserToken.builder().token(UUID.randomUUID().toString()).organisation(organisation).build());
    persist(
        Setting.builder()
            .key("first.setting")
            .value("first")
            .type(SettingType.ALPHANUMERIC)
            .createdBy(alice)
            .tenant(organisation)
            .build());
    persist(
        Setting.builder()
            .key("second.setting")
            .value("second")
            .type(SettingType.ALPHANUMERIC)
            .createdBy(alice)
            .tenant(organisation)
            .build());
    persistVote(alice, firstProposal);
    persistVote(bob, firstProposal);
    persistVote(alice, secondProposal);

    entityManager.flush();
    entityManager.clear();

    assertThat(count("User", "organisation.id", organisation.getId())).isEqualTo(2);
    assertThat(count("Gathering", "organisation.id", organisation.getId())).isEqualTo(2);
    assertThat(count("Gathering", "startedBy.id", alice.getId())).isEqualTo(2);
    assertThat(count("Participation", "owner.id", alice.getId())).isEqualTo(3);
    assertThat(count("Participation", "event.id", first.getId())).isEqualTo(3);
    assertThat(count("UserToken", "organisation.id", organisation.getId())).isEqualTo(2);
    assertThat(count("Setting", "createdBy.id", alice.getId())).isEqualTo(2);
    assertThat(count("Setting", "tenant.id", organisation.getId())).isEqualTo(2);
    assertThat(count("Vote", "voter.id", alice.getId())).isEqualTo(2);
    assertThat(count("Vote", "proposal.id", firstProposal.getId())).isEqualTo(2);
  }

  @Test
  void usernamesRemainUniqueWithinAnOrganisationButCanBeReusedInAnother() {
    Tenant first = persist(new Tenant("first-" + UUID.randomUUID()));
    Tenant second = persist(new Tenant("second-" + UUID.randomUUID()));
    persist(new User("same-name", "First user", "unused-test-hash", first));
    persist(new User("same-name", "Second user", "unused-test-hash", second));
    entityManager.flush();
    entityManager.clear();
    assertThat(count("User", "organisation.id", first.getId())).isEqualTo(1);
    assertThat(count("User", "organisation.id", second.getId())).isEqualTo(1);

    persist(
        new User(
            "same-name",
            "Duplicate user",
            "unused-test-hash",
            entityManager.find(Tenant.class, first.getId())));
    assertThatThrownBy(() -> entityManager.flush()).isInstanceOf(PersistenceException.class);
  }

  @Test
  void aUserMustBelongToAnOrganisation() {
    assertThatThrownBy(
            () -> {
              persist(new User("orphan", "Orphan user", "unused-test-hash", null));
              entityManager.flush();
            })
        .isInstanceOf(PersistenceException.class);
  }

  private <T> T persist(T entity) {
    entityManager.persist(entity);
    return entity;
  }

  private void persistVote(User user, VoteProposal proposal) {
    Vote vote = new Vote();
    vote.setVoter(user);
    vote.setProposal(proposal);
    persist(vote);
  }

  private long count(String entity, String reference, UUID id) {
    return entityManager
        .createQuery(
            "select count(e) from " + entity + " e where e." + reference + " = :id", Long.class)
        .setParameter("id", id)
        .getSingleResult();
  }
}
