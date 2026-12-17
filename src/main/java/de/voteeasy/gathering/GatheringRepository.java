package de.voteeasy.gathering;

import de.voteeasy.tenant.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface GatheringRepository extends JpaRepository<Gathering, UUID> {
    Set<Gathering> findByOrganisation(final Tenant tenant);
    long countAllByOrganisation(final Tenant tenant);
    Optional<Gathering> findByIdAndOrganisation(final UUID id, Tenant tenant);
}