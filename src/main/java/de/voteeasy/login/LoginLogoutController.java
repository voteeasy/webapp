package de.voteeasy.login;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@Slf4j
public class LoginLogoutController {
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/")
    public ModelAndView showAppWelcomePage() {
        return new ModelAndView("app/index.html");
    }

    @GetMapping("/login")
    public ModelAndView login() {
        return new ModelAndView("login.html");
    }
}
