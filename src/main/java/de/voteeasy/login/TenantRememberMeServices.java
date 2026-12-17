package de.voteeasy.login;

import de.voteeasy.user.ApplicationUser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.rememberme.TokenBasedRememberMeServices;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

/** Keeps the organisation in the signed identity without changing the application's principal. */
public class TenantRememberMeServices extends TokenBasedRememberMeServices {
    public TenantRememberMeServices(final String key, final UserDetailsService users) {
        super(key, identity -> loadIdentity(users, identity), RememberMeTokenAlgorithm.SHA256);
    }

    @Override
    protected String retrieveUserName(final Authentication authentication) {
        ApplicationUser user = (ApplicationUser) authentication.getPrincipal();
        String identity = LoginTenantAuthenticationFilter.toUserNameWithTenant(
                user.getUsername(), user.getTenant().getTenantName());
        // Spring separates cookie fields with colons; encode the identity so names cannot add fields.
        return Base64.getUrlEncoder().withoutPadding().encodeToString(identity.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    protected UserDetails processAutoLoginCookie(final String[] tokens, final HttpServletRequest request,
            final HttpServletResponse response) {
        RememberedUser verified = (RememberedUser) super.processAutoLoginCookie(tokens, request, response);
        return verified.original;
    }

    private static UserDetails loadIdentity(final UserDetailsService users, final String identity) {
        String decoded;
        try {
            decoded = new String(Base64.getUrlDecoder().decode(identity), StandardCharsets.UTF_8);
        } catch (final IllegalArgumentException ex) {
            throw new UsernameNotFoundException("Invalid Remember-me identity");
        }
        return new RememberedUser(identity, users.loadUserByUsername(decoded));
    }

    private static final class RememberedUser extends User {
        private final UserDetails original;

        private RememberedUser(final String identity, final UserDetails original) {
            super(identity, original.getPassword(), original.isEnabled(), original.isAccountNonExpired(),
                    original.isCredentialsNonExpired(), original.isAccountNonLocked(), original.getAuthorities());
            this.original = original;
        }
    }
}
