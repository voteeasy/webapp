package de.voteeasy.login;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.RequestMethod;

@Slf4j
public class LoginTenantAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    public static final String FORM_FIELD_TENANT = "organisation";
    private static final String ORDER_OF_PARAMS = "%s%s%s";
    public static final String USER_TENANT_SEPARATOR = "\u2028";

    // for testing and consistent usage
    public static String toUserNameWithTenant(@Nullable final String userName, @Nullable final String tenantName) {
        if (userName == null) {
            userName = "";
        }
        if (tenantName == null) {
            tenantName = "";
        }

        if (userName.contains(USER_TENANT_SEPARATOR) || tenantName.contains(USER_TENANT_SEPARATOR)) {
            throw new BadCredentialsException("Username and organisation must not contain the reserved login separator.");
        }
        return String.format(ORDER_OF_PARAMS, userName.trim().toLowerCase(), USER_TENANT_SEPARATOR, tenantName.trim().toLowerCase());
    }

    @Override
    public Authentication attemptAuthentication(final HttpServletRequest request, final HttpServletResponse response)
            throws AuthenticationException {
        if (!RequestMethod.POST.name().equals(request.getMethod())) {
            log.error("Invalid authentication method invoked, was: {}", request);
            throw new AuthenticationServiceException("Unsupported authentication method used: " + request.getMethod());
        }

        UsernamePasswordAuthenticationToken authRequest = extractAuthParametersFromRequest(request);
        setDetails(request, authRequest);
        return this.getAuthenticationManager().authenticate(authRequest);
    }

    private UsernamePasswordAuthenticationToken extractAuthParametersFromRequest(final HttpServletRequest request) {
        String password = obtainPassword(request);
        if (password == null) {
            password = "";
        }

        return new UsernamePasswordAuthenticationToken(toUserNameWithTenant(obtainUsername(request), obtainTenant(request)), password);
    }

    private String obtainTenant(final HttpServletRequest request) {
        return request.getParameter(FORM_FIELD_TENANT);
    }
}