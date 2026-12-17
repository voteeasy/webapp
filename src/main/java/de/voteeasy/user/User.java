package de.voteeasy.user;

import de.voteeasy.tenant.Tenant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;

@Entity
@AllArgsConstructor(access = AccessLevel.PACKAGE)
@Builder
@Getter
@Setter
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"tenant_name", "user_name"})
)
public class User implements Serializable, Comparable<User> {
    @Serial
    private static final long serialVersionUID = -7005112921626299481L;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @Column(length = 100, nullable = false)
    private String userName;
    @Column(length = 100, nullable = false)
    private String fullName;
    @Column(nullable = false)
    private String passwordHash;
    @Column
    private String resetToken;
    @Builder.Default
    @Column
    private Long createdAt = System.currentTimeMillis();

    // to allow for later administration
    @Column
    @Builder.Default
    private boolean enabled = true;

    // explicitly set to eager to avoid no session errors
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"))
    @Builder.Default
    private Collection<Role> roles = new HashSet<>();

    // explicitly set to eager to avoid no session errors
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "tenant_name", nullable = false)
    private Tenant organisation;

    public User() {

    }

    public User(final UUID id, final String userName, final String fullName, final String passwordHash, final Long createdAt, final boolean enabled, final Collection<Role> roles, final Tenant organisation) {
        this.id = id;
        this.userName = userName;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
        this.enabled = enabled;
        this.roles = roles;
        this.organisation = organisation;
    }

    public User(final String userName, final String fullName, final String passwordHash, final Tenant organisation) {
        this.userName = userName;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.organisation = organisation;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(resetToken, user.resetToken) && enabled == user.enabled && Objects.equals(id, user.id) && Objects.equals(userName, user.userName) && Objects.equals(fullName, user.fullName) && Objects.equals(passwordHash, user.passwordHash) && Objects.equals(createdAt, user.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userName, fullName, passwordHash, createdAt, enabled);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("User{");
        sb.append("id=").append(id);
        sb.append(", userName='").append(userName).append('\'');
        sb.append(", fullName='").append(fullName).append('\'');
        sb.append(", passwordHash='").append(passwordHash).append('\'');
        sb.append(", createdAt=").append(createdAt);
        sb.append(", enabled=").append(enabled);
        sb.append(", resetToken=").append(resetToken);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public int compareTo(final User o) {
        return Comparator.comparing(User::getFullName).thenComparing(User::getUserName).thenComparing(User::getCreatedAt).compare(this, o);
    }
}
