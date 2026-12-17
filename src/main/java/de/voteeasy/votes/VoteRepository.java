package de.voteeasy.votes;

import de.voteeasy.tenant.Tenant;
import de.voteeasy.user.User;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, UUID> {
  Set<Vote> findByVoter(final User user);

  Set<Vote> findByProposal(final VoteProposal voteProposal);

  Optional<Vote> findByVoterAndProposal(final User user, VoteProposal voteProposal);

  Long deleteAllByProposal(final VoteProposal voteProposal);

  long countAllByVoter_Organisation(final Tenant tenant);
}
