package de.voteeasy.seeding;

import de.voteeasy.user.RoleService;

/** Roles shared by profile bootstrap and the example account definitions. */
public enum SeedRole {
    USER,
    ADMIN,
    TENANT_ADMIN;

    public String getAuthority() {
        return RoleService.ROLE_PREFIX + name();
    }
}
