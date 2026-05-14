package factory.controller;

import factory.parts.*;
import factory.storage.Storage;
import factory.workers.AssembleCarTask;
import threadpool.ThreadPool;

public class Controller implements Runnable {
    private final Storage<Car> finishedStorage;
    private final Storage<Body> bodyStorage;
    private final Storage<Motor> motorStorage;
    private final Storage<Accessory> accessoryStorage;
    private final ThreadPool pool;
    private final int minStock;
    private volatile boolean isRunning = true;
    private Thread thread;

    public Controller(Storage<Car> finishedStorage, Storage<Body> bodyStorage,
                      Storage<Motor> motorStorage, Storage<Accessory> accessoryStorage,
                      ThreadPool pool, int minStock) {
        this.finishedStorage = finishedStorage;
        this.bodyStorage = bodyStorage;
        this.motorStorage = motorStorage;
        this.accessoryStorage = accessoryStorage;
        this.pool = pool;
        this.minStock = minStock;
        this.thread = new Thread(this, "Controller");
    }

    public void start() { thread.start(); }
    public void stop() { isRunning = false; thread.interrupt(); }

    @Override
    public void run() {
        while (finishedStorage.size() < minStock) {
            pool.submit(new AssembleCarTask(
                    bodyStorage, motorStorage, accessoryStorage, finishedStorage));
        }

        while (isRunning) {
            synchronized (finishedStorage) {
                try {
                    finishedStorage.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }

                while (finishedStorage.size() < minStock) {
                    pool.submit(new AssembleCarTask(
                            bodyStorage, motorStorage, accessoryStorage, finishedStorage));
                }
            }
        }
    }
}