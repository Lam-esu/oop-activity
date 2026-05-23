package com.secureapp.config;

import io.github.cdimascio.dotenv.Dotenv;

public final class AppConfig {
    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    private AppConfig() {}

    public static String get(String key) {
        String envValue = System.getenv(key);
        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }

        String dotenvValue = dotenv.get(key);
        if (dotenvValue != null && !dotenvValue.isBlank()) {
            return dotenvValue;
        }

        throw new IllegalStateException("Missing required environment variable: " + key);
    }
}
