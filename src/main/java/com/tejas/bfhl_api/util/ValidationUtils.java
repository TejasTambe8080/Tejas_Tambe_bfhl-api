package com.tejas.bfhl_api.util;

import java.util.regex.Pattern;

public class ValidationUtils {
    
    private static final Pattern NUMERIC_PATTERN = Pattern.compile("^-?\\d+(\\.\\d+)?$");
    private static final Pattern ALPHABETIC_PATTERN = Pattern.compile("^[a-zA-Z]+$");
    private static final Pattern ALPHANUMERIC_PATTERN = Pattern.compile("^[a-zA-Z0-9]+$");
    
    public static boolean isValidString(String str) {
        if (str == null) {
            return false;
        }
        String trimmed = str.trim();
        return !trimmed.isEmpty() && !"null".equalsIgnoreCase(trimmed);
    }
    
    public static boolean isNumeric(String str) {
        if (!isValidString(str)) {
            return false;
        }
        return NUMERIC_PATTERN.matcher(str.trim()).matches();
    }
    
    public static boolean isAlphabetic(String str) {
        if (!isValidString(str)) {
            return false;
        }
        return ALPHABETIC_PATTERN.matcher(str.trim()).matches();
    }
    
    public static boolean isAlphanumeric(String str) {
        if (!isValidString(str)) {
            return false;
        }
        return ALPHANUMERIC_PATTERN.matcher(str.trim()).matches() && !isNumeric(str) && !isAlphabetic(str);
    }
    
    public static boolean isVowel(char c) {
        c = Character.toUpperCase(c);
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }
}