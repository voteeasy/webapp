package de.voteeasy.invitation;

import de.voteeasy.serviceresult.ServiceResult;
import de.voteeasy.user.UserRegistrationService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Optional;

@Service
@Slf4j
@Transactional
@Validated
public class RegisterByUserTokenService {
    private static final ServiceResult ERROR = ServiceResult.builder().status(HttpStatus.FORBIDDEN).messageKey("token.redeemedAlready").build();
    private final UserTokenRepository userTokenRepository;
    private final UserRegistrationService userRegistrationService;

    @Autowired
    public RegisterByUserTokenService(final UserTokenRepository userTokenRepository, final final UserRegistrationService userRegistrationService) {
        this.userTokenRepository = userTokenRepository;
        this.userRegistrationService = userRegistrationService;
    }

    private Optional<UserToken> getToken(final String token) {
        return userTokenRepository.findByTokenIgnoreCaseAndOrganisationEnabledIsTrue(token);
    }

    public ServiceResult redeemToken(@Valid @NotNull final final RegisterByUserTokenForm form) {
        // 1.check if token exists with trim to avoid copy&paste errors
        String token = form.getToken();
        if (StringUtils.isEmpty(token)) {
            log.info("Unable to redeem empty token.");
            return ERROR;
        }

        // 2. Only active, unredeemed tokens in an enabled organisation may be used.
        Optional<UserToken> userToken = getToken(token.trim());
        if (userToken.isEmpty() || !userToken.get().isEnabled() || userToken.get().getRedeemedAt() != null) {
            log.info("Token '{}' cannot be redeemed as the organisation or token is disabled, unknown or already redeemed.", maskTokenForLog(token));
            return ERROR;
        }

        return userRegistrationService.createUserFromToken(form, userToken.get().getOrganisation());
    }

    private static String maskTokenForLog(final String token) {
        // Never reveal a short token or allow user-supplied line breaks to forge log entries.
        String safeToken = token.trim().replaceAll("[\\p{Cntrl}\\p{Zl}\\p{Zp}]", "?");
        if (safeToken.length() < 9) {
            return "...";
        }
        return safeToken.substring(0, 3) + "..." + safeToken.substring(safeToken.length() - 3);
    }
}
