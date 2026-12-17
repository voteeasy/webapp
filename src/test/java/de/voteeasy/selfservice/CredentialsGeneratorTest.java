package de.voteeasy.selfservice;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CredentialsGeneratorTest {

  @Test
  void generateSecureRandomString() {
    assertThat(CredentialsGenerator.generateSecureRandomString()).isNotNull();
  }

  @Test
  void asBcryptHashAddsPrefixCorrectly() {
    assertThat(CredentialsGenerator.asBcryptHash("test")).startsWith("{bcrypt}");
    assertThat(CredentialsGenerator.asBcryptHash("test")).hasSizeGreaterThanOrEqualTo(10);
  }
}
