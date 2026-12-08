package de.voteeasy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(ReadinessFailureITests.FailedDatabase.class)
class ReadinessFailureITests extends AbstractIT {
    @Autowired
    private MockMvc mvc;

    @TestConfiguration(proxyBeanMethods = false)
    static class FailedDatabase {
        @Bean
        HealthIndicator dbHealthIndicator() {
            return () -> Health.down().withDetail("connection", "private-database-details").build();
        }
    }

    @Test
    void databaseFailureStopsReadinessWithoutLeakingDetailsOrFailingLiveness() throws Exception {
        mvc.perform(get("/actuator/health/readiness"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(content().string("{\"status\":\"DOWN\"}"));
        mvc.perform(get("/actuator/health/liveness"))
                .andExpect(status().isOk()).andExpect(content().string("{\"status\":\"UP\"}"));
    }
}
