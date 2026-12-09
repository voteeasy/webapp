package de.voteeasy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthContributor;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.boot.health.registry.HealthContributorRegistry;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ReadinessFailureITests extends AbstractIT {
    @Autowired
    private MockMvc mvc;

    @Autowired
    private HealthContributorRegistry contributors;

    @Test
    void databaseFailureStopsReadinessWithoutLeakingDetailsOrFailingLiveness() throws Exception {
        HealthContributor original = contributors.unregisterContributor("db");
        assertThat(original).isNotNull();
        try {
            // Simulate a failed DB probe without interrupting the shared test database.
            contributors.registerContributor("db", (HealthIndicator) () ->
                    Health.down().withDetail("connection", "private-database-details").build());
            mvc.perform(get("/actuator/health/readiness"))
                    .andExpect(status().isServiceUnavailable())
                    .andExpect(content().string("{\"status\":\"DOWN\"}"));
            mvc.perform(get("/actuator/health/liveness"))
                    .andExpect(status().isOk()).andExpect(content().string("{\"status\":\"UP\"}"));
        } finally {
            contributors.unregisterContributor("db");
            contributors.registerContributor("db", original);
        }
    }
}
