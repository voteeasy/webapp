package de.voteeasy.invitation;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import de.voteeasy.user.UserRegistrationService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.FORBIDDEN;

@ExtendWith(MockitoExtension.class)
class RegisterByUserTokenLoggingTest {
    @Mock
    private UserTokenRepository tokens;
    @Mock
    private UserRegistrationService registration;
    @InjectMocks
    private RegisterByUserTokenService service;

    private Logger logger;
    private Level originalLevel;
    private ListAppender<ILoggingEvent> appender;

    @BeforeEach
    void captureLogs() {
        logger = (Logger) LoggerFactory.getLogger(RegisterByUserTokenService.class);
        originalLevel = logger.getLevel();
        logger.setLevel(Level.INFO);
        appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
    }

    @AfterEach
    void restoreLogger() {
        logger.detachAppender(appender);
        appender.stop();
        logger.setLevel(originalLevel);
    }

    static Stream<Arguments> maskedTokens() {
        return Stream.of(
                Arguments.of("ABCDEF12345", "ABC...345"),
                Arguments.of("  ABCDEF12345  ", "ABC...345"),
                Arguments.of("12345678-AB", "123...-AB"),
                Arguments.of("ABCDEFGHI", "ABC...GHI"),
                Arguments.of("A", "..."),
                Arguments.of("ABCDEF", "..."),
                Arguments.of("ABCDEFGH", "..."),
                Arguments.of("   ", "..."),
                Arguments.of("A\nBDEF1234\nZ", "A?B...4?Z"),
                Arguments.of("A\u2028BDEF1234\u2029Z", "A?B...4?Z")
        );
    }

    @ParameterizedTest
    @MethodSource("maskedTokens")
    void rejectedTokensAppearOnlyAsMaskedLogArguments(String token, String expected) {
        assertThat(service.redeemToken(RegisterByUserTokenForm.builder().token(token).build()).getStatus())
                .isEqualTo(FORBIDDEN);
        assertThat(appender.list).singleElement().satisfies(event -> {
            assertThat(event.getArgumentArray()).containsExactly(expected);
            assertThat(event.getFormattedMessage()).contains("Token '" + expected + "' cannot be redeemed")
                    .doesNotContain(token, "\n", "\r", "\u2028", "\u2029");
        });
        // Masking must affect logging only, not the value used for the database lookup.
        verify(tokens).findByTokenIgnoreCaseAndOrganisationEnabledIsTrue(token.trim());
        verifyNoInteractions(registration);
    }

    @ParameterizedTest
    @ValueSource(strings = {"disabled", "redeemed"})
    void knownButUnusableTokensAreAlsoMasked(String state) {
        String token = "ABCDEF12345";
        UserToken stored = UserToken.builder().token(token).enabled(!state.equals("disabled"))
                .redeemedAt(state.equals("redeemed") ? 1L : null).build();
        when(tokens.findByTokenIgnoreCaseAndOrganisationEnabledIsTrue(token)).thenReturn(Optional.of(stored));
        assertThat(service.redeemToken(RegisterByUserTokenForm.builder().token(token).build()).getStatus())
                .isEqualTo(FORBIDDEN);
        assertThat(appender.list).singleElement().satisfies(event -> {
            assertThat(event.getArgumentArray()).containsExactly("ABC...345");
            assertThat(event.getFormattedMessage()).doesNotContain(token);
        });
        verifyNoInteractions(registration);
    }

    @ParameterizedTest
    @NullAndEmptySource
    void emptyTokensDoNotLogAValueOrQueryTheDatabase(String token) {
        assertThat(service.redeemToken(RegisterByUserTokenForm.builder().token(token).build()).getStatus())
                .isEqualTo(FORBIDDEN);
        assertThat(appender.list).singleElement().satisfies(event ->
                assertThat(event.getFormattedMessage()).isEqualTo("Unable to redeem empty token."));
        verifyNoInteractions(tokens, registration);
    }
}
