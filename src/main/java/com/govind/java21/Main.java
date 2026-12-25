package com.govind.java21;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Java 21 Complete Guide");

        RecordsExample.Developer developer =
                new RecordsExample.Developer("Govind", "Java Backend Developer");
        System.out.println("Record: " + developer);

        System.out.println("Switch result: "
                + PatternMatchingExample.describe("Java"));

        SealedTypesExample.Shape circle = new SealedTypesExample.Circle(2);
        System.out.printf("Sealed type: Circle area = %.2f%n",
                SealedTypesExample.area(circle));

        System.out.println("Sequenced collection first: "
                + SequencedCollectionsExample.firstLanguage());

        System.out.println("Virtual thread tasks completed: "
                + VirtualThreadsExample.runTasks(5));
    }
}
