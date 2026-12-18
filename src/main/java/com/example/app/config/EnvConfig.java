package com.example.app.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.net.URI;
import java.util.List;

/** Loads `.env` entries into JVM system properties without overriding process environment vars. */
public final class EnvConfig {

  private static final List<String> REQUIRED_KEYS = List.of("PORT", "APP_URL", "API_BASE_URL");

  private EnvConfig() {}

  public static void load() {
    Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    for (String key : REQUIRED_KEYS) {
      String existing = System.getenv(key);
      if (existing == null || existing.isBlank()) {
        existing = System.getProperty(key);
      }
      if (existing == null || existing.isBlank()) {
        String value = dotenv.get(key);
        if (value == null || value.isBlank()) {
          throw new IllegalStateException(
              "Missing required environment variable: "
                  + key
                  + ". Define it in the environment or copy .env.example to .env.");
        }
        System.setProperty(key, value.trim());
      }
    }

    validatePort(get("PORT"));
    validateUri("APP_URL", get("APP_URL"));
    validateUri("API_BASE_URL", get("API_BASE_URL"));
  }

  public static String get(String key) {
    String envValue = System.getenv(key);
    if (envValue != null && !envValue.isBlank()) {
      return envValue.trim();
    }
    return System.getProperty(key, "").trim();
  }

  private static void validatePort(String rawPort) {
    try {
      int port = Integer.parseInt(rawPort);
      if (port < 1 || port > 65535) {
        throw new IllegalStateException("PORT must be between 1 and 65535, got: " + port);
      }
    } catch (NumberFormatException e) {
      throw new IllegalStateException("PORT must be a valid integer, got: " + rawPort, e);
    }
  }

  private static void validateUri(String key, String rawUri) {
    try {
      URI uri = URI.create(rawUri);
      if (uri.getScheme() == null || uri.getHost() == null) {
        throw new IllegalStateException(key + " must be an absolute URL, got: " + rawUri);
      }
    } catch (IllegalArgumentException e) {
      throw new IllegalStateException(key + " is not a valid URL: " + rawUri, e);
    }
  }
}
