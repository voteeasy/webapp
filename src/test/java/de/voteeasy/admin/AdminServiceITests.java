package de.voteeasy.admin;

import de.voteeasy.AbstractIT;
import de.voteeasy.tenant.Tenant;
import de.voteeasy.tenant.TenantRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DirtiesContext
@Transactional
public class AdminServiceITests extends AbstractIT {
    @Autowired
    private AdminService adminService;

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private TenantRepository tenantRepository;

    @Test
    void serviceIsWiredInCorrectly() {
        assertThat(tenantRepository).isNotNull();
        assertThat(adminService).isNotNull();
    }

    @Test
    void countsForUnknownTenantId() {
        CardinalityResult result = adminService.calculateCardinalities(UUID.randomUUID());
        assertThat(result).isNotNull();
    }

    @Test
    void verifyNativeQueriesForAllTenants() {
        CardinalityResult result = adminService.calculateCardinalities();
        assertThat(result).isNotNull();
        assertThat(result.getTableCardinalities()).hasSize(11); // 10 data tables plus ROLE

        // Other integration tests may have committed fixtures; compare against the actual database, not an empty one.
        Map<String, String> tables = Map.ofEntries(
                Map.entry("Gathering", "gathering"), Map.entry("User", "public.user"),
                Map.entry("Role", "role"), Map.entry("VoteProposal", "vote_proposal"),
                Map.entry("Vote", "vote"), Map.entry("Tenant", "tenant"), Map.entry("Option", "option"),
                Map.entry("Participation", "participation"), Map.entry("PersistentLogins", "persistent_logins"),
                Map.entry("UserToken", "user_token"), Map.entry("Setting", "setting"));
        tables.forEach((name, table) -> assertThat(result.getTableCardinalities().get(name))
                .as("cardinality of %s", name).isEqualTo(jdbc.queryForObject("select count(*) from " + table, Long.class)));
    }

    @Test
    void verifyNativeQueriesWithSpecificTenant() {
        // create example tenant
        String name = "statistics-" + UUID.randomUUID();
        Tenant t = new Tenant(name);
        tenantRepository.save(t);

        Optional<Tenant> tenant = tenantRepository.findByName(name);
        assertThat(tenant).isPresent();

        CardinalityResult result = adminService.calculateCardinalities(tenant.get().getId());
        assertThat(result).isNotNull();
        assertThat(result.getTableCardinalities()).hasSize(10);
        assertThat(result.getTableCardinalities().get("Tenant")).isEqualTo(1L);
        assertThat(result.getTableCardinalities().get("PersistentLogins")).isEqualTo(0L);
    }

}
