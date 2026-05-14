package factory.dealers;

import factory.parts.Car;
import factory.storage.Storage;
import factory.logger.FactoryLogger;

public class Dealer implements Runnable {
    private final int id;
    private final Storage<Car> storage;
    private final FactoryLogger logger;
    private long delay;
    private volatile boolean isRunning = true;
    private Thread thread;

    public Dealer(int id, Storage<Car> storage, long delay, FactoryLogger logger) {
        this.id = id;
        this.storage = storage;
        this.delay = delay;
        this.logger = logger;
        this.thread = new Thread(this, "Dealer-" + id);
    }

    public void start() { thread.start(); }
    public void stop() { isRunning = false; thread.interrupt(); }
    public void setDelay(long delay) { this.delay = delay; }

    @Override
    public void run() {
        while (isRunning) {
            try {
                Car car = storage.get();
                String msg = String.format("Dealer %d: Auto %d (Body: %d, Motor: %d, Accessory: %d)",
                        id, car.getId(), car.getBody().getId(), car.getMotor().getId(), car.getAccessory().getId());
                logger.log(msg);
                System.out.println(msg);
                synchronized (storage) {
                    storage.notifyAll();
                }
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}