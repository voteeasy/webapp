package de.voteeasy.votes;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class VoteProposalFormMapperTest {

    @Test
    void toEntityPreservesPunctuationAndStillTrimsOptions() {
        VoteProposalForm form = VoteProposalForm.builder().options(List.of(" A;B ", "C,D", "E/F", "G\\H", " ")).build();
        final VoteProposal entity = VoteProposalFormMapper.toEntity(form);
        assertThat(entity).isNotNull();
        assertThat(entity.getOptions()).extracting(Option::getName)
                .containsExactlyInAnyOrder("A;B", "C,D", "E/F", "G\\H");
    }
}