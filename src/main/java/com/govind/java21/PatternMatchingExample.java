package com.govind.java21;

public final class PatternMatchingExample {
    private PatternMatchingExample() { }

    public static String describe(Object value) {
        return switch (value) {
            case String text when text.equalsIgnoreCase("Java") ->
                    "Java developer";
            case String text -> "Text with " + text.length() + " characters";
            case Integer number -> "Integer: " + number;
            case null -> "No value";
            default -> "Other type";
        };
    }
}
