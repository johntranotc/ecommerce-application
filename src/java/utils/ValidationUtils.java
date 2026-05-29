package utils;

public class ValidationUtils {

    private ValidationUtils() {
    }

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static int parseIntSafe(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static double parseDoubleSafe(String value, double defaultValue) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static boolean isPositiveInt(int value) {
        return value > 0;
    }

    public static boolean isValidRating(int rating) {
        return rating >= 1 && rating <= 5;
    }

    public static boolean isSuspiciousReviewText(String text) {
        if (isEmpty(text)) {
            return true;
        }

        String clean = text.trim().toLowerCase();

        if (clean.length() < 10) {
            return true;
        }
        if (clean.equals("ok") || clean.equals("good") || clean.equals("bad")) {
            return true;
        }

        return false;
    }
}
