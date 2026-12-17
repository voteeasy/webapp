package de.voteeasy.votes.result;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class RelatedGathering {
  UUID id;
  String name;
}
