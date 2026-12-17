package de.voteeasy.votes;

import de.voteeasy.tenant.Tenant;
import java.util.Set;
import java.util.UUID;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OptionRepository extends JpaRepository<Option, UUID> {
  Set<Option> findByNameInAndVoteProposalEquals(
      Set<String> names, final VoteProposal voteProposal, Sort sort);

  long countAllByVoteProposal_Gathering_Organisation(final Tenant tenant);
}
