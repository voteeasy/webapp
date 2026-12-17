package de.voteeasy.invitation;

import de.voteeasy.tenant.Tenant;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface UserTokenRepository extends JpaRepository<UserToken, UUID> {
    // COUNT: all not-already redeemed token including disabled tokens
    long countByRedeemedAtIsNullAndOrganisation(final Tenant organisation);

    // COUNT: enabled, unredeemed tokens available for registration
    long countByEnabledIsTrueAndRedeemedAtIsNullAndOrganisation(final Tenant organisation);

    // COUNT: all disabled tokens
    long countByEnabledIsFalseAndOrganisation(final Tenant organisation);

    // COUNT: all already redeemed token
    long countByRedeemedAtIsNotNullAndOrganisation(final Tenant organisation);

    long countAllByOrganisation(final Tenant organisation);

    // all existing tokens
    Set<UserToken> findAllByOrganisation(final Tenant organisation, Sort sort);

    // all usable tokens
    Set<UserToken> findAllByEnabledIsTrueAndRedeemedAtIsNullAndOrganisation(final Tenant organisation);

    Optional<UserToken> findByIdAndOrganisation(final UUID tenantId, Tenant organisation);

    Optional<UserToken> findByTokenIgnoreCaseAndOrganisationEnabledIsTrue(final String token);

    Optional<UserToken> findByTokenIgnoreCase(final String token);
}
