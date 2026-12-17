package de.voteeasy.seeding;

import lombok.Getter;

/** Definitions for the organisations created during bootstrap. */
@Getter
public enum SeedTenant {
    GARTENVEREIN("Gartenverein", false, false),
    PARTEI("Partei", true, false),
    VOTE_EASY("VoteEasy", true, true);

    private final String tenantName;
    private final boolean enabled;
    private final boolean isSuperAdmin;

    SeedTenant(final String tenantName, final boolean enabled, final boolean isSuperAdmin) {
        this.tenantName = tenantName;
        this.enabled = enabled;
        this.isSuperAdmin = isSuperAdmin;
    }
}
