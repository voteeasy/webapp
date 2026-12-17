package de.voteeasy.selfservice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import jakarta.servlet.http.HttpServletRequest;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class QrCodeServiceTest {

  @Mock private HttpServletRequest httpServletRequest;

  private QrCodeService qrCodeService;

  @BeforeEach
  void setUp() {
    this.qrCodeService = new QrCodeService();
  }

  @Test
  void setupWorkedFine() {
    assertThat(this.qrCodeService).isNotNull();
  }

  @Test
  void localhostLinkGeneration() {
    when(httpServletRequest.getLocalName()).thenReturn("localhosti");
    when(httpServletRequest.getLocalPort()).thenReturn(4711);
    String url =
        qrCodeService.generateLink(
            httpServletRequest,
            new QrCodeService.QrCodeParameter(
                "myTenant", "myUser", "myPassword", Optional.empty(), Optional.empty()));
    assertThat(url)
        .contains("http://localhosti:4711/")
        .contains("login?")
        .contains("myTenant")
        .contains("myUser")
        .contains("myPassword");
  }

  @Test
  void nonLocalLinkGeneration() {
    when(httpServletRequest.getLocalName()).thenReturn("reallydeployed");
    String url =
        qrCodeService.generateLink(
            httpServletRequest,
            new QrCodeService.QrCodeParameter(
                "myTenant", "myUser", "myPassword", Optional.empty(), Optional.empty()));
    assertThat(url)
        .contains("http://localhost:8080/")
        .contains("login?")
        .contains("myTenant")
        .contains("myUser")
        .contains("myPassword");
  }

  @Test
  void loginLinkPreservesReservedCharactersAndUnicode() {
    var parameters =
        new QrCodeService.QrCodeParameter(
            "Organisation & ä", "user/name+1", "test/+&%=#? ä", Optional.empty(), Optional.empty());
    String url = qrCodeService.generateLink(httpServletRequest, parameters);
    String[] query = URI.create(url).getRawQuery().split("&");
    assertThat(query).hasSize(3);
    assertThat(Arrays.stream(query).map(value -> URLDecoder.decode(value, StandardCharsets.UTF_8)))
        .containsExactly(
            "tt=" + parameters.tenant(), "uu=" + parameters.user(), "pp=" + parameters.password());
    assertThat(qrCodeService.createQrCode(httpServletRequest, parameters).getContent())
        .isEqualTo(url);
  }

  @Test
  void renderQrCodeWithNoRealRequest() {
    assertThat(
            qrCodeService.renderQrCode(
                httpServletRequest,
                new QrCodeService.QrCodeParameter(
                    "myTenant", "myUser", "myPassword", Optional.empty(), Optional.empty())))
        .isNotNull();
  }

  @Test
  void renderQrCodeWithLongURLToProvokeInternalError() {
    when(httpServletRequest.getLocalName())
        .thenReturn("localhost" + StringUtils.repeat(UUID.randomUUID().toString(), 1000));
    assertThat(
            qrCodeService.renderQrCode(
                httpServletRequest,
                new QrCodeService.QrCodeParameter(
                    "myTenant", "myUser", "myPassword", Optional.empty(), Optional.empty())))
        .isNotNull();
  }
}
