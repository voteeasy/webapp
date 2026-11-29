package de.voteeasy.login;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static de.voteeasy.login.LoginTenantAuthenticationFilter.USER_TENANT_SEPARATOR;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoginTenantAuthenticationFilterTest {
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;
    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private LoginTenantAuthenticationFilter filter;

    @Test
    void objectCreatable() {
        assertThat(filter).isNotNull();
    }

    @Test
    void nullsafeArgs() {
        assertThat(LoginTenantAuthenticationFilter.toUserNameWithTenant(null, null)).isEqualTo(USER_TENANT_SEPARATOR);
    }

    @Test
    void nullsafeForArgUser() {
        assertThat(LoginTenantAuthenticationFilter.toUserNameWithTenant("usr", null)).isEqualTo("usr" + USER_TENANT_SEPARATOR);
    }

    @Test
    void nullsafeForArgTenant() {
        assertThat(LoginTenantAuthenticationFilter.toUserNameWithTenant(null, "tenant")).isEqualTo(USER_TENANT_SEPARATOR + "tenant");
    }

    @Test
    void showHowTenantAndUsernameAreEncodedAndLowercased() {
        assertThat(LoginTenantAuthenticationFilter.toUserNameWithTenant("usrNA", "tenanT")).isEqualTo("usrna" + USER_TENANT_SEPARATOR + "tenant");
    }

    @ParameterizedTest
    @CsvSource({"user13, tenant", "user, tenant13", "user1313, tenant1313"})
    void numericThirteenIsNotUsedAsSeparator(String user, String tenant) {
        assertThat(LoginTenantAuthenticationFilter.toUserNameWithTenant(user, tenant))
                .isEqualTo(user + USER_TENANT_SEPARATOR + tenant);
    }

    @Test
    void separatorInEitherInputIsRejected() {
        assertThatThrownBy(() -> LoginTenantAuthenticationFilter.toUserNameWithTenant("user" + USER_TENANT_SEPARATOR, "tenant"))
                .isInstanceOf(BadCredentialsException.class);
        assertThatThrownBy(() -> LoginTenantAuthenticationFilter.toUserNameWithTenant("user", USER_TENANT_SEPARATOR + "tenant"))
                .isInstanceOf(BadCredentialsException.class);
    }

    @Test
    void separatorInjectionDoesNotReachAuthenticationManager() {
        when(request.getMethod()).thenReturn("POST");
        when(request.getParameter(eq("password"))).thenReturn("syntheticPassword");
        when(request.getParameter(eq("username"))).thenReturn("user" + USER_TENANT_SEPARATOR + "injected");
        when(request.getParameter(eq("organisation"))).thenReturn("tenant");
        assertThatThrownBy(() -> filter.attemptAuthentication(request, response))
                .isInstanceOf(BadCredentialsException.class);
        verifyNoInteractions(authenticationManager);
    }

    @Test
    void errorIfNotPostDuringLogin() {
        when(request.getMethod()).thenReturn("UNKNOWN");
        assertThatThrownBy(() -> filter.attemptAuthentication(request, response))
                .isInstanceOf(AuthenticationServiceException.class);
    }

    @Test
    void extractAllLoginFieldsProperlyByObjectInvocationsOnly() {
        when(request.getMethod()).thenReturn("POST");
        when(request.getParameter(eq("password"))).thenReturn("noCleartextpasswords");

        assertThat(filter.attemptAuthentication(request, response)).isNull();

        verify(authenticationManager).authenticate(any());
        verify(request).getParameter(eq("username"));
        verify(request).getParameter(eq("password"));
        verify(request).getParameter(eq("organisation"));
    }

    @Test
    void nullsafePasswordExtraction() {
        when(request.getMethod()).thenReturn("POST");

        assertThat(filter.attemptAuthentication(request, response)).isNull();
        verify(request).getParameter(eq("password"));
        verify(request).getParameter(eq("organisation"));
    }

}