package de.voteeasy.configuration;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;

class LocalFrontendAssetsTest {
  private static final Path RESOURCES = Path.of("src/main/resources");

  @Test
  void templatesDoNotDownloadScriptsOrStylesheetsFromOtherOrigins() throws Exception {
    try (var templates = Files.walk(RESOURCES.resolve("templates"))) {
      for (Path template : templates.filter(path -> path.toString().endsWith(".html")).toList()) {
        var document = Jsoup.parse(Files.readString(template));
        for (var asset : document.select("script[src], link[rel=stylesheet][href]")) {
          String url = asset.attr(asset.tagName().equals("script") ? "src" : "href");
          assertThat(url)
              .as("Local asset in %s", template)
              .doesNotStartWith("http:")
              .doesNotStartWith("https:")
              .doesNotStartWith("//");
        }
      }
    }
  }

  @Test
  void templatesUseBootstrapFiveAttributesAndUtilities() throws Exception {
    try (var templates = Files.walk(RESOURCES.resolve("templates"))) {
      for (Path path : templates.filter(file -> file.toString().endsWith(".html")).toList()) {
        String html = Files.readString(path);
        assertThat(html)
            .as("Bootstrap 5 template %s", path)
            .doesNotContain(
                "data-toggle=",
                "data-target=",
                "data-dismiss=",
                "data-backdrop=",
                "data-keyboard=",
                "form-group",
                "sr-only",
                "btn-block",
                "class=\"close\"");
      }
    }
  }

  @Test
  void bootstrapCssAndBundleUseTheSameFiveXRelease() throws Exception {
    assertThat(Files.readString(RESOURCES.resolve("static/css/bootstrap.min.css")))
        .containsPattern("Bootstrap\\s+v5\\.3\\.9");
    assertThat(Files.readString(RESOURCES.resolve("static/js/bootstrap.bundle.min.js")))
        .contains("Bootstrap v5.3.9");
    String scripts = Files.readString(RESOURCES.resolve("templates/fragments/loadJs.html"));
    assertThat(scripts.indexOf("/js/jquery.min.js"))
        .isLessThan(scripts.indexOf("/js/bootstrap.bundle.min.js"));
    assertThat(scripts).doesNotContain("/js/popper", "/js/bootstrap.min.js");
  }
}
