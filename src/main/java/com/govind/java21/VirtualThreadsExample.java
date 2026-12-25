package com.govind.java21;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class VirtualThreadsExample {
    private VirtualThreadsExample() { }

    public static int runTasks(int taskCount) throws InterruptedException {
        if (taskCount < 0) {
            throw new IllegalArgumentException("taskCount must not be negative");
        }

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<Integer>> results = new ArrayList<>();
            for (int i = 0; i < taskCount; i++) {
                final int taskNumber = i;
                results.add(executor.submit(() -> taskNumber));
            }

            int completed = 0;
            for (Future<Integer> result : results) {
                try {
                    result.get();
                    completed++;
                } catch (java.util.concurrent.ExecutionException exception) {
                    throw new IllegalStateException("Task failed", exception.getCause());
                }
            }
            return completed;
        }
    }
}
