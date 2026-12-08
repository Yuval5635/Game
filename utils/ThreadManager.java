package utils;

import java.util.ArrayList;

public class ThreadManager {

    private static ThreadManager instance;

    public static ThreadManager getInstance() {
        if (instance == null)
            instance = new ThreadManager();
        return instance;
    }

    private ArrayList<Runnable> tasks;
    public static final int CPS = 1; // ClicksPerSecond

    private ThreadManager() {
        tasks = new ArrayList<Runnable>();
    }

    public void addTask(Runnable task) {
        tasks.add(task);
    }

    public void removeTask(Runnable task) {
        tasks.removeIf(t -> t.getClass() == task.getClass());
    }

    public void run() {
        Thread[] threads = new Thread[tasks.size() + 1];
        for (int i = 1; i < threads.length; i++) {
            threads[i] = new Thread(tasks.get(i - 1));
        }

        threads[0] = new Thread(() -> {
            try {
                Thread.sleep(1000 / ThreadManager.CPS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        for (Thread thread : threads) {
            thread.run();
        }

        try {

            for (Thread thread : threads) {
                thread.join();
            }

        } catch (InterruptedException e) {
            for (Thread thread : threads) {
                thread.interrupt();
            }
        }
    }
}