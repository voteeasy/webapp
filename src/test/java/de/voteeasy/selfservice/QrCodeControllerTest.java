package de.voteeasy.selfservice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.voteeasy.AbstractIT;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

class QrCodeControllerTest extends AbstractIT {

  @Autowired private QrCodeController controller;

  @Autowired private MockMvc mvc;

  @ParameterizedTest
  @ValueSource(
      strings = {
        "simple",
        "test/password",
        "test+password",
        "test&password=1",
        "test%password#?",
        "test passwordä"
      })
  void queryParametersRenderImagesWithReservedCharacters(String password) throws Exception {
    URI uri =
        URI.create(
            "/qr?tenant=synthetic-tenant&user=synthetic-user&password="
                + URLEncoder.encode(password, StandardCharsets.UTF_8));
    var result =
        mvc.perform(get(uri))
            .andExpect(status().isOk())
            .andExpect(content().contentType("image/png"))
            .andReturn();
    var image =
        ImageIO.read(new ByteArrayInputStream(result.getResponse().getContentAsByteArray()));
    assertThat(image).isNotNull();
    assertThat(image.getWidth()).isPositive();
    assertThat(image.getHeight()).isPositive();
  }

  @Test
  void queryParametersSupportCustomColours() throws Exception {
    mvc.perform(
            get("/qr")
                .param("tenant", "synthetic")
                .param("user", "synthetic")
                .param("password", "test/password")
                .param("ink", "green")
                .param("paper", "red"))
        .andExpect(status().isOk())
        .andExpect(content().contentType("image/png"));
  }

  @Test
  void queryParametersRequirePassword() throws Exception {
    mvc.perform(get("/qr").param("tenant", "synthetic").param("user", "synthetic"))
        .andExpect(status().isBadRequest());
  }

  @Test
  void generateQrCodeWithExternalParametersAndDefaultColors() throws Exception {
    var result =
        mvc.perform(get("/qr/yourtenant/youruser/yourpassword"))
            .andExpect(status().isOk())
            .andExpect(content().contentType("image/png"))
            .andReturn();

    assertThat(result).isNotNull();
    assertThat(result.getResponse().getContentAsString()).isNotNull();
  }

  @Test
  void generateQrCodeWithExternalParametersIncludingColors() throws Exception {
    var result =
        mvc.perform(get("/qr/yourtenant/youruser/yourpassword/green/red"))
            .andExpect(status().isOk())
            .andExpect(content().contentType("image/png"))
            .andReturn();

    assertThat(result).isNotNull();
    assertThat(result.getResponse().getContentAsString()).isNotNull();
  }
}
