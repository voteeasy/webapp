package de.voteeasy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class SecurityITests extends AbstractIT {

    @Autowired
    private MockMvc mvc;

    @WithMockUser(value = "spring")
    @Test
    void givenAnInvalidURL_anErrorPageIsShown() throws Exception {
        mvc.perform(get("/unknown/unknown").contentType(MediaType.TEXT_HTML))
                .andExpect(status().is4xxClientError());
    }

    @ParameterizedTest
    @ValueSource(strings = {"/css/bootstrap.min.css", "/css/style.css", "/css/show-password-toggle.min.css",
            "/css/vendor/fontawesome/css/all.min.css", "/css/vendor/flag-icons/css/flag-icons.min.css"})
    void stylesheetsAreAvailableWithoutAuthentication(String path) throws Exception {
        mvc.perform(get(path)).andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("text/css"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"/css/vendor/fontawesome/webfonts/fa-solid-900.woff2",
            "/css/vendor/fontawesome/webfonts/fa-regular-400.woff2",
            "/css/vendor/flag-icons/flags/1x1/de.svg", "/css/vendor/flag-icons/flags/1x1/gb.svg",
            "/css/vendor/flag-icons/flags/4x3/de.svg", "/css/vendor/flag-icons/flags/4x3/gb.svg"})
    void iconFilesAreAvailableWithoutAuthentication(String path) throws Exception {
        mvc.perform(get(path)).andExpect(status().isOk());
    }

    @ParameterizedTest
    @ValueSource(strings = {"/actuator/health/readiness", "/actuator/health/liveness"})
    void probesAreAnonymousAndExposeOnlyTheStatus(String path) throws Exception {
        mvc.perform(get(path).accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().string("{\"status\":\"UP\"}"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"/actuator/health", "/actuator/env", "/actuator/beans"})
    void otherActuatorPathsAreNotAnonymous(String path) throws Exception {
        mvc.perform(get(path)).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
    }

    @Test
    void privateApplicationPartShouldBeProtected() throws Exception {
        mvc.perform(
                get("/gatherings/"))
                .andExpect(
                        status().is3xxRedirection()
                ).andExpect(redirectedUrl("/login"));
    }

    @Test
    @WithMockUser(
            username = "user",
            roles = {"USER", "ADMIN"}
    )
    void logoutRouteIsUnprotectedAndRedirectsToLogin() throws Exception {
        mvc.perform(
                get("/logout"))
                .andExpect(
                        status().is3xxRedirection()
                ).andExpect(redirectedUrl("/login?success"));
    }
}
