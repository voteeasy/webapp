package de.voteeasy.seeding;

import de.voteeasy.user.Role;
import de.voteeasy.user.RoleRepository;
import lombok.extern.slf4j.Slf4j;

import jakarta.validation.constraints.NotNull;
import java.util.Optional;

@Slf4j
public class ProfileSeedDataCreator {
    private static void createIfNotExistingWithCorrectPrefix(final SeedRole definition, final RoleRepository roleRepository) {
        String roleName = definition.name();
        Optional<Role> role = roleRepository.findByName(definition.getAuthority());
        if (role.isPresent()) {
            log.info("Not recreating already existing role with name {}", roleName);
            return;
        }

        roleRepository.save(new Role(definition.getAuthority()));

        log.info("Created role {}", roleName);
    }

    public void bootstrapRoleData(@NotNull final RoleRepository roleRepository) {
        log.info("Bootstrapping ROLE data ....");

        for (SeedRole definition : SeedRole.values()) {
            createIfNotExistingWithCorrectPrefix(definition, roleRepository);
        }
        log.info("ROLE - Bootstrapping finished with {} roles", roleRepository.count());
    }

}
