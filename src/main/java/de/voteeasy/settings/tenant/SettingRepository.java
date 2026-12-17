package de.voteeasy.settings.tenant;

import de.voteeasy.tenant.Tenant;
import java.util.Set;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SettingRepository extends JpaRepository<Setting, UUID> {
  Long deleteAllByTenant(final Tenant tenant);

  Set<Setting> getAllByTenant(final Tenant tenant);

  long countAllByTenant(final Tenant tenant);

  Set<Setting> findAllByKeyIgnoreCaseAndScopeAndTenant(
      final String key, SettingScope scope, final Tenant tenant);

  @Query(
      "SELECT new de.voteeasy.settings.tenant.SettingKeyUsage(s.key, COUNT(s.key), s.scope, s.type) FROM Setting s WHERE s.scope = :scope GROUP BY s.key, s.scope, s.type ORDER BY s.key")
  Set<SettingKeyUsage> getAllByScope(final SettingScope scope);
}
