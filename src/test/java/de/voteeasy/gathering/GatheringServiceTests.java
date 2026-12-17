package de.voteeasy.gathering;

import static org.assertj.core.api.Assertions.assertThat;

import de.voteeasy.AbstractIT;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class GatheringServiceTests extends AbstractIT {

  @Autowired private GatheringService gatheringService;

  @Test
  void ensureGatheringTableIsEmptyAfterBootup() {
    assertThat(gatheringService.getAllWithTenantCheck()).isEmpty();
  }

  @Test
  void deleteWithUnknownIdDoesNotThrowException() {
    gatheringService.deleteCascadinglyWithoutTenantCheck(UUID.randomUUID());
  }

  @Test
  void getWithUnknownIdDoesNotThrowException() {
    assertThat(gatheringService.getWithTenantCheck(UUID.randomUUID())).isEmpty();
  }
}
