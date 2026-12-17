package de.voteeasy.serviceresult;

import java.util.HashMap;
import java.util.Map;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

/**
 * Base result class that allows all operations to transfer
 *
 * <ul>
 *   <li>a message key to be shown in the UI
 *   <li>a type of result similar to HTTP status codes
 *   <li>named parameters to transfer results into the UI/to the caller
 * </ul>
 */
@Data
@Builder(access = AccessLevel.PUBLIC)
public class ServiceResult {
  private String messageKey;
  private HttpStatus status;

  @Builder.Default private Map<String, String> payload = new HashMap<>();

  public void add(final String key, final String value) {
    payload.put(key, value);
  }

  public String get(final String key) {
    return payload.getOrDefault(key, "");
  }
}
