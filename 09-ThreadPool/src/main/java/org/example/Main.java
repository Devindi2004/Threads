package org.example;

public class Main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 10; i++) {
            Runnable runnable = new MyRunnable("Thread " + i);
            executorService.execute(runnable);
        }
        executorService.shutdown();
    }
}