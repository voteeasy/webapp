package de.voteeasy.seeding;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SeedDefinitionsTest {
    @Test
    void roleDefinitionsPreserveAuthorityNames() {
        assertThat(SeedRole.values()).extracting(SeedRole::getAuthority)
                .containsExactly("ROLE_USER", "ROLE_ADMIN", "ROLE_TENANT_ADMIN");
    }

    @Test
    void tenantDefinitionsPreserveNamesAndFlags() {
        assertThat(SeedTenant.values()).extracting(SeedTenant::getTenantName)
                .containsExactly("Gartenverein", "Partei", "VoteEasy");
        assertThat(SeedTenant.GARTENVEREIN.isEnabled()).isFalse();
        assertThat(SeedTenant.PARTEI.isEnabled()).isTrue();
        assertThat(SeedTenant.VOTE_EASY.isEnabled()).isTrue();
        assertThat(SeedTenant.values()).filteredOn(SeedTenant::isSuperAdmin)
                .containsExactly(SeedTenant.VOTE_EASY);
    }

    @Test
    void userDefinitionsPreserveNamesAndHashes() {
        assertThat(SeedUser.values()).extracting(SeedUser::getUsername)
                .containsExactly("gongbing", "emil", "traudel", "sandmann");
        assertThat(SeedUser.values()).extracting(SeedUser::getDisplayName)
                .containsExactly("Gongbing", "Emil", "Traudel", "Sandmann");
        for (SeedUser account : SeedUser.values()) {
            assertThat(account.getPasswordHash()).matches("\\{bcrypt}\\$2a\\$10\\$[./A-Za-z0-9]{53}");
        }
    }

    @Test
    void roleListsCannotBeModifiedOrAccumulateTenantAdminPrivileges() {
        assertThatThrownBy(() -> SeedUser.GONGBING.getRoles().add(SeedRole.TENANT_ADMIN))
                .isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> SeedUser.GONGBING.rolesFor(SeedTenant.VOTE_EASY).clear())
                .isInstanceOf(UnsupportedOperationException.class);
        assertThat(SeedUser.GONGBING.rolesFor(SeedTenant.VOTE_EASY))
                .containsExactly(SeedRole.USER, SeedRole.ADMIN, SeedRole.TENANT_ADMIN);
        assertThat(SeedUser.GONGBING.rolesFor(SeedTenant.PARTEI))
                .containsExactly(SeedRole.USER, SeedRole.ADMIN);
    }

    @ParameterizedTest
    @EnumSource(SeedTenant.class)
    void regularUsersNeverReceiveAdministrativeRoles(SeedTenant tenant) {
        assertThat(SeedUser.EMIL.rolesFor(tenant)).containsExactly(SeedRole.USER);
        assertThat(SeedUser.TRAUDEL.rolesFor(tenant)).containsExactly(SeedRole.USER);
    }

    @ParameterizedTest
    @EnumSource(SeedTenant.class)
    void adminUsersReceiveTenantAdminOnlyInMasterTenant(SeedTenant tenant) {
        List<SeedRole> expected = tenant == SeedTenant.VOTE_EASY
                ? List.of(SeedRole.USER, SeedRole.ADMIN, SeedRole.TENANT_ADMIN)
                : List.of(SeedRole.USER, SeedRole.ADMIN);
        assertThat(SeedUser.GONGBING.rolesFor(tenant)).containsExactlyElementsOf(expected);
        assertThat(SeedUser.SANDMANN.rolesFor(tenant)).containsExactlyElementsOf(expected);
    }
}
