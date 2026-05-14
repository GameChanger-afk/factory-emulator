package threadpool;

import java.util.ArrayList;
import java.util.List;

public class ThreadPool {
    private final List<Task> queue = new ArrayList<>();
    private final List<Thread> workers = new ArrayList<>();
    private boolean isRunning = true;

    public ThreadPool(int size) {
        for (int i = 0; i < size; i++) {
            Thread worker = new Thread(this::workerLoop);
            worker.setName("Worker-"+(i+1));
            worker.start();
            workers.add(worker);
        }
    }

    private void workerLoop() {
        while(isRunning) {
            Task task = null;
            synchronized (queue) {
                while (queue.isEmpty() && isRunning) {
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                if (!queue.isEmpty()) {
                    task = queue.remove(0);
                }
            }
            if (task != null) {
                task.run();
            }
        }
    }

    public void stop() {
        isRunning = false;
        synchronized (queue) {
            queue.notifyAll();
        }
        for (Thread worker : workers) {
            try {
                worker.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void submit(Task task) {
        synchronized (queue) {
            queue.add(task);
            queue.notify();
        }
    }
        public int getQueueSize() {
        synchronized (queue) {
            return queue.size();
        }
    }
}
