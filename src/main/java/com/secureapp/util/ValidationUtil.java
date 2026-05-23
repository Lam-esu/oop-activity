package com.secureapp.util;

public final class ValidationUtil {
    private ValidationUtil() {}

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidRecordInput(String title, String description, String category) {
        return !isBlank(title)
                && !isBlank(description)
                && !isBlank(category)
                && title.length() <= 150
                && category.length() <= 80;
    }
}
