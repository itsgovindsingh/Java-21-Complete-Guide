package com.govind.java21;

import java.util.List;

public final class SequencedCollectionsExample {
    private SequencedCollectionsExample() { }

    public static String firstLanguage() {
        List<String> languages = List.of("Java", "Kotlin", "Scala");
        return languages.getFirst();
    }

    public static String lastLanguage() {
        List<String> languages = List.of("Java", "Kotlin", "Scala");
        return languages.getLast();
    }
}
