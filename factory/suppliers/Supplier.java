package factory.suppliers;

import factory.storage.Storage;

public abstract class Supplier<T> implements Runnable {
    protected Storage<T> storage;
    private long delay;
    private volatile boolean isRunning = true;
    private Thread thread;

    public Supplier(Storage<T> storage, long delay) {
        this.storage = storage;
        this.delay = delay;
        this.thread = new Thread(this);
    }

    public void start() { thread.start(); }
    public void stop() { isRunning = false; thread.interrupt(); }
    public void setDelay(long delay) { this.delay = delay; }

    @Override
    public void run() {
        while (isRunning) {
            try {
                T item = createItem();
                storage.put(item);
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    protected abstract T createItem();
}