package de.voteeasy.seeding;

import de.voteeasy.tenant.Tenant;
import de.voteeasy.tenant.TenantRepository;
import de.voteeasy.user.Role;
import de.voteeasy.user.RoleRepository;
import de.voteeasy.user.User;
import de.voteeasy.user.UserRepository;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Slf4j
public class UserSeedDataCreator {
    /**
     * Retain name of the org for gathering seeding and tenant protection.
     */
    public static final String VOTE_EASY = SeedTenant.VOTE_EASY.getTenantName();
    static final List<String> TENANTS = Arrays.stream(SeedTenant.values()).map(SeedTenant::getTenantName).toList();

    private static void prepareTenantData(final TenantRepository tenantRepository) {
        log.info("Bootstrapping TENANT data ....");
        for (SeedTenant definition : SeedTenant.values()) {
            String name = definition.getTenantName();
            if (tenantRepository.findByName(name).isPresent()) {
                log.info("Tenant {} already exists, will skip tenant seeding for it.", name);
                continue;
            }
            Tenant tenant = new Tenant(name);
            tenant.setEnabled(definition.isEnabled());
            tenantRepository.save(tenant);
            if (!definition.isEnabled()) {
                log.warn("Tenant {} is disabled and no user will be allowed to login.", name);
            }
        }
        log.info("TENANT - Bootstrapping finished with {} tenants", tenantRepository.count());
    }

    public void bootstrapUserRelatedData(@NotNull final RoleRepository roleRepository, @NotNull final UserRepository userRepository, @NotNull final TenantRepository tenantRepository) {
        log.info("Bootstrapping USER data ....");
        prepareTenantData(tenantRepository);

        for (SeedTenant definition : SeedTenant.values()) {
            String name = definition.getTenantName();
            Optional<Tenant> targetTenant = tenantRepository.findByName(name);
            if (targetTenant.isEmpty()) {
                log.error("Tenant {} not found - will shutdown immediately.", name);
                System.exit(-1);
                return;
            }
            Tenant tenant = targetTenant.orElseThrow();
            EnumMap<SeedRole, Role> roles = new EnumMap<>(SeedRole.class);
            try {
                for (SeedRole role : SeedRole.values()) {
                    roles.put(role, roleRepository.findByName(role.getAuthority()).orElseThrow());
                }
            } catch (final NoSuchElementException e) {
                log.error("One of the expected roles does not exist. Will stop the application now.", e);
                System.exit(-1);
                return;
            }

            // Preserve the existing all-or-nothing gate; do not alter accounts on later starts.
            if (userRepository.getByUserInTenant(SeedUser.GONGBING.getUsername(), tenant).isEmpty()) {
                log.info("Bootstrapping example users");
                if (definition.isSuperAdmin()) {
                    log.warn("Current tenant has users with TENANT_ADMIN rights.");
                }
                for (SeedUser account : SeedUser.values()) {
                    userRepository.save(User.builder()
                            .organisation(tenant)
                            .fullName(account.getDisplayName())
                            .userName(account.getUsername())
                            .passwordHash(account.getPasswordHash())
                            .roles(account.rolesFor(definition).stream().map(roles::get).toList())
                            .build());
                }
            }
            for (SeedUser account : SeedUser.values()) {
                log.info("Tenant {} is running with bootstrapped user {}", name, account.getUsername());
            }
        }
        log.info("USER - Bootstrapping finished");
    }
}
