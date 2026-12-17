package de.voteeasy.votes;

import de.voteeasy.gathering.Gathering;
import de.voteeasy.tenant.Tenant;
import java.util.Set;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteProposalRepository extends JpaRepository<VoteProposal, UUID> {
  Set<VoteProposal> findByName(final String name);

  Set<VoteProposal> findByGatheringAndStartedAtNotNullAndStoppedAtNotNullOrderByStoppedAt(
      final Gathering gathering);

  long countAllByGathering_Organisation(final Tenant tenant);
}
