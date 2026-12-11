package de.voteeasy.configuration;

import de.voteeasy.login.LeaveEventsUponLogoutSuccessHandler;
import de.voteeasy.login.LoginTenantAuthenticationFilter;
import de.voteeasy.login.TenantRememberMeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.RememberMeServices;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;
import org.springframework.security.web.context.DelegatingSecurityContextRepository;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.RequestAttributeSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

import javax.sql.DataSource;
import java.util.List;

@Configuration
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true) // to make PreAuthorize work
@EnableWebSecurity
public class AuthenticationConfiguration {
    private static final String REMEMBER_ME_KEY = "voteEasyRememberMeKey";

    private final UserDetailsService userDetailsService;

    private final LeaveEventsUponLogoutSuccessHandler leaveEventsUponLogoutSuccessHandler;

    private final DataSource dataSource;

    @Autowired
    public AuthenticationConfiguration(@Qualifier("VoteEasyUserDetailsService") final UserDetailsService userDetailsService, final LeaveEventsUponLogoutSuccessHandler leaveEventsUponLogoutSuccessHandler, final DataSource dataSource) {
        this.userDetailsService = userDetailsService;
        this.leaveEventsUponLogoutSuccessHandler = leaveEventsUponLogoutSuccessHandler;
        this.dataSource = dataSource;
    }

    private String[] permitAllUris() {
        return List.of("/manifest.json", "/log**", "/register*", "/qr/**", "/static/**", "/img/**", "/css/**", "/js/**", "/**.png", "/**.ico").toArray(new String[]{});
    }

    @Bean
    @Order(1)
    public SecurityFilterChain filterChain(final HttpSecurity http, final RememberMeServices rememberMeServices) {
        http.addFilterBefore(loginTenantAuthenticationFilter(rememberMeServices), UsernamePasswordAuthenticationFilter.class);
        http.securityContext(
                (securityContext) -> securityContext.securityContextRepository(securityContextRepository()));

        http.authorizeHttpRequests((authorizeRequests) ->
                authorizeRequests
                        .requestMatchers(HttpMethod.GET, "/actuator/health/liveness", "/actuator/health/readiness").permitAll()
                        .requestMatchers(permitAllUris()).permitAll()
                        .anyRequest().authenticated()
        );

        http.csrf(AbstractHttpConfigurer::disable);

        http.formLogin(formLogin ->
                formLogin
                        .loginPage("/login")
                        .defaultSuccessUrl("/")
                        .failureHandler(failureHandler())
                        .permitAll()
        );

        http.userDetailsService(userDetailsService);

        http.logout(logoutConfiguration ->
                logoutConfiguration.permitAll()
                        .logoutSuccessUrl("/login?success") // does not work with custom handler
                        .logoutSuccessHandler(leaveEventsUponLogoutSuccessHandler)
                        .logoutRequestMatcher(PathPatternRequestMatcher.withDefaults().matcher("/logout"))
                        .clearAuthentication(true)
                        .invalidateHttpSession(true)
                        .deleteCookies("remember-me", "JSESSIONID")
        );

        http.rememberMe(rememberMeConfiguration ->
                rememberMeConfiguration
                        .key(REMEMBER_ME_KEY)
                        .rememberMeServices(rememberMeServices)
        );

        return http.build();
    }

    @Bean
    public RememberMeServices rememberMeServices(@Autowired final UserDetailsService userDetailsService) {
        TenantRememberMeServices rememberMe = new TenantRememberMeServices(REMEMBER_ME_KEY, userDetailsService);
        rememberMe.setTokenValiditySeconds(20_000);
        return rememberMe;
    }

    @Bean
    public PersistentTokenRepository persistentTokenRepository() {
        JdbcTokenRepositoryImpl db = new JdbcTokenRepositoryImpl();
        db.setDataSource(dataSource);
        return db;
    }

    @Bean
    public LoginTenantAuthenticationFilter loginTenantAuthenticationFilter(final RememberMeServices rememberMeServices) {
        final LoginTenantAuthenticationFilter filter = new LoginTenantAuthenticationFilter();
        filter.setAuthenticationManager(authenticationManager(null));
        filter.setSecurityContextRepository(securityContextRepository());
        filter.setAuthenticationFailureHandler(failureHandler());
        filter.setRememberMeServices(rememberMeServices);
        return filter;
    }

    @Bean
    public SimpleUrlAuthenticationFailureHandler failureHandler() {
        return new SimpleUrlAuthenticationFailureHandler("/login?error");
    }

    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new DelegatingSecurityContextRepository(new RequestAttributeSecurityContextRepository(),
                new HttpSessionSecurityContextRepository());
    }

    @Bean
    public AuthenticationManager authenticationManager(final HttpSecurity http) {
        return http.getSharedObject(AuthenticationManagerBuilder.class).build();
    }
}
