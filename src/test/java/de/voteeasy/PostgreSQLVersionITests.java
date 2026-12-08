package de.voteeasy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

/** Keeps the runtime and Compose baseline aligned with issue #46. */
class PostgreSQLVersionITests extends AbstractIT {
    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void integrationDatabaseRunsPostgreSQL19() {
        Integer version = jdbc.queryForObject("SELECT current_setting('server_version_num')::integer", Integer.class);
        assertThat(version).isBetween(190000, 199999);
    }

    @Test
    void composeUsesTheSameImageAndTheVersionedDataLayout() throws Exception {
        String compose = Files.readString(Path.of("docker-compose.yml"));
        assertThat(compose).contains("image: " + postgreSQLContainer.getDockerImageName())
                .contains("postgres:/var/lib/postgresql\n")
                .doesNotContain("postgres:/var/lib/postgresql/data");
    }
}
