package de.voteeasy.seeding;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * Fixed example accounts; hashes are preserved from the original seed definitions. Their name is
 * their password.
 */
@Getter
public enum SeedUser {
  GONGBING(
      "gongbing",
      "Gongbing",
      "{bcrypt}$2a$10$YaeZWIX3MAgdV0i/O5VAD.SmOiQAPeQFD00iVwecEnwe7xZ98AiaG",
      SeedRole.USER,
      SeedRole.ADMIN),
  EMIL(
      "emil",
      "Emil",
      "{bcrypt}$2a$10$pX5rXeUbru0eJHnVs25KuexoelApZ2jG4YIiap8atZ7bpgROacMNO",
      SeedRole.USER),
  TRAUDEL(
      "traudel",
      "Traudel",
      "{bcrypt}$2a$10$WCAZLREfCASHpdOvz.OKeefuQG3U1Y13Y3StuIMntRZl8xP4n23oe",
      SeedRole.USER),
  SANDMANN(
      "sandmann",
      "Sandmann",
      "{bcrypt}$2a$10$B7NvQNookfkGTDNYFb.TfuW.6NuyLhpQN9gCSVgN65GkXjKBRgOvO",
      SeedRole.USER,
      SeedRole.ADMIN);

  private final String username;
  private final String displayName;
  private final String passwordHash;
  private final List<SeedRole> roles;

  SeedUser(
      final String username,
      final String displayName,
      final String passwordHash,
      final SeedRole... roles) {
    this.username = username;
    this.displayName = displayName;
    this.passwordHash = passwordHash;
    this.roles = List.of(roles);
  }

  public List<SeedRole> rolesFor(final SeedTenant tenant) {
    if (!tenant.isSuperAdmin() || !roles.contains(SeedRole.ADMIN)) {
      return roles;
    }
    List<SeedRole> tenantRoles = new ArrayList<>(roles);
    tenantRoles.add(SeedRole.TENANT_ADMIN);
    return List.copyOf(tenantRoles);
  }
}
