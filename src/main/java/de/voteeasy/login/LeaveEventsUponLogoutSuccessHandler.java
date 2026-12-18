package de.voteeasy.login;

import de.voteeasy.participation.ParticipationService;
import de.voteeasy.user.ApplicationUser;
import de.voteeasy.user.User;
import de.voteeasy.user.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LeaveEventsUponLogoutSuccessHandler extends SimpleUrlLogoutSuccessHandler {
  private final ParticipationService participationService;

  private final UserRepository userRepository;

  @Autowired
  public LeaveEventsUponLogoutSuccessHandler(
      final ParticipationService participationService, final UserRepository userRepository) {
    this.participationService = participationService;
    this.userRepository = userRepository;
  }

  @Override
  public void onLogoutSuccess(
      final HttpServletRequest request,
      final HttpServletResponse response,
      final Authentication authentication)
      throws IOException, ServletException {

    if (authentication != null
        && authentication.getPrincipal() instanceof ApplicationUser userDetails) {

      Optional<User> user =
          userRepository.getForLogin(
              userDetails.getUsername(), userDetails.getTenant().getTenantName());
      user.ifPresent(
          u ->
              log.info(
                  "User {} has been logged out {}.",
                  u.getId(),
                  participationService.leave(u).getStatus().name()));
    } else {
      log.info(
          "Unable to perform proper logout due to wrong class of UserCredentials, this is okay during test runs.");
    }

    // redirect to loginSuccessUrl :)
    String URL = request.getContextPath() + "/login?success";
    response.setStatus(HttpStatus.OK.value());
    response.sendRedirect(URL);

    super.onLogoutSuccess(request, response, authentication);
  }
}
