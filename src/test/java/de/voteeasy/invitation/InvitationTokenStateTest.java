package de.voteeasy.invitation;

import de.voteeasy.AbstractIT;
import de.voteeasy.tenant.Tenant;
import de.voteeasy.tenant.TenantRepository;
import de.voteeasy.user.Role;
import de.voteeasy.user.RoleRepository;
import de.voteeasy.user.UserRegistrationService;
import de.voteeasy.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
class InvitationTokenStateTest extends AbstractIT {
    @Autowired
    private TenantRepository tenantRepository;
    @Autowired
    private UserTokenRepository tokenRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RegisterByUserTokenService registrationService;
    @Autowired
    private UserRegistrationService userRegistrationService;
    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    void ensureUserRoleExists() {
        if (roleRepository.findByName("ROLE_USER").isEmpty()) {
            roleRepository.saveAndFlush(new Role("ROLE_USER"));
        }
    }

    private Tenant createTenant() {
        return tenantRepository.save(new Tenant("token-state-" + UUID.randomUUID()));
    }

    private UserToken createToken(Tenant tenant, boolean enabled, Long redeemedAt) {
        return tokenRepository.save(UserToken.builder().token(UUID.randomUUID().toString().toUpperCase())
                .organisation(tenant).enabled(enabled).redeemedAt(redeemedAt).build());
    }

    private RegisterByUserTokenForm form(UserToken token) {
        return RegisterByUserTokenForm.builder().token(token.getToken())
                .password("syntheticPassword").passwordAgain("syntheticPassword").build();
    }

    @Test
    void disabledTokenCannotCreateAnAccountOrBeMarkedRedeemed() {
        UserToken token = createToken(createTenant(), false, null);
        assertThat(registrationService.redeemToken(form(token)).getStatus()).isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(userRepository.findByUserNameIgnoreCase(token.getToken())).isEmpty();
        assertThat(tokenRepository.findById(token.getId()).orElseThrow().getRedeemedAt()).isNull();
    }

    @Test
    void tokenInDisabledOrganisationCannotCreateAnAccount() {
        Tenant tenant = createTenant();
        tenant.setEnabled(false);
        tenantRepository.saveAndFlush(tenant);
        UserToken token = createToken(tenant, true, null);
        assertThat(registrationService.redeemToken(form(token)).getStatus()).isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(userRepository.findByUserNameIgnoreCase(token.getToken())).isEmpty();
        assertThat(token.getRedeemedAt()).isNull();
    }

    @Test
    void directUserCreationCannotBypassTokenDeactivation() {
        Tenant tenant = createTenant();
        UserToken token = createToken(tenant, false, null);
        assertThat(userRegistrationService.createUserFromToken(form(token), tenant).getStatus()).isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(userRepository.findByUserNameIgnoreCase(token.getToken())).isEmpty();
        assertThat(token.getRedeemedAt()).isNull();
    }

    @Test
    void redeemedTokenCannotBeReusedEvenWithoutAnExistingAccount() {
        UserToken token = createToken(createTenant(), true, 123L);
        assertThat(registrationService.redeemToken(form(token)).getStatus()).isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(token.getRedeemedAt()).isEqualTo(123L);
        assertThat(userRepository.findByUserNameIgnoreCase(token.getToken())).isEmpty();
    }

    @Test
    void reactivationAllowsExactlyOneSuccessfulRedemption() {
        UserToken token = createToken(createTenant(), false, null);
        token.setEnabled(true);
        tokenRepository.saveAndFlush(token);
        RegisterByUserTokenForm form = form(token);
        form.setToken(" " + token.getToken().toLowerCase() + " ");
        assertThat(registrationService.redeemToken(form).getStatus()).isEqualTo(HttpStatus.OK);
        assertThat(token.getRedeemedAt()).isNotNull();
        assertThat(userRepository.findByUserNameIgnoreCase(token.getToken())).isPresent();
        assertThat(registrationService.redeemToken(form).getStatus()).isEqualTo(HttpStatus.FORBIDDEN);
    }

    @Test
    void usableCountExcludesDisabledRedeemedAndForeignTokens() {
        Tenant tenant = createTenant();
        UserToken token = createToken(tenant, true, null);
        createToken(createTenant(), true, null);
        assertThat(tokenRepository.countByEnabledIsTrueAndRedeemedAtIsNullAndOrganisation(tenant)).isEqualTo(1);
        token.setEnabled(false);
        tokenRepository.saveAndFlush(token);
        assertThat(tokenRepository.countByEnabledIsTrueAndRedeemedAtIsNullAndOrganisation(tenant)).isZero();
        // The general open count remains available for existing administrative statistics.
        assertThat(tokenRepository.countByRedeemedAtIsNullAndOrganisation(tenant)).isEqualTo(1);
        token.setEnabled(true);
        token.setRedeemedAt(123L);
        tokenRepository.saveAndFlush(token);
        assertThat(tokenRepository.countByEnabledIsTrueAndRedeemedAtIsNullAndOrganisation(tenant)).isZero();
    }
}
