package factory.workers;

import factory.parts.*;
import factory.storage.Storage;
import threadpool.Task;

public class AssembleCarTask implements Task {
    
    private Storage<Body> bodyStorage;
    private Storage<Motor> motorStorage;
    private Storage<Accessory> accessoryStorage;
    private Storage<Car> finishedStorage;
    private static int totalProduced = 0;

    public AssembleCarTask(Storage<Body> bodyStorage, Storage<Motor> motorStorage, 
                           Storage<Accessory> accessoryStorage, Storage<Car> finishedStorage) {
        this.bodyStorage = bodyStorage;
        this.motorStorage = motorStorage;
        this.accessoryStorage = accessoryStorage;
        this.finishedStorage = finishedStorage;
    }

    @Override
    public void run() {
        try {
            Body body = bodyStorage.get();
            Motor motor = motorStorage.get();
            Accessory accessory = accessoryStorage.get();
            Car car = new Car(body, motor, accessory);
            totalProduced++;
            finishedStorage.put(car);
            System.out.println("[" + Thread.currentThread().getName() + "] Assembled car: " + car);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static int getTotalProduced() {
        return totalProduced;
    }
}