import factory.config.Config;
import factory.controller.Controller;
import factory.dealers.Dealer;
import factory.logger.FactoryLogger;
import factory.parts.*;
import factory.storage.Storage;
import factory.suppliers.*;
import factory.gui.FactoryGUI;
import threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Config cfg = new Config("factory.properties");
        Storage<Body> bodySt = new Storage<>(cfg.getInt("StorageBodySize", 50));
        Storage<Motor> motorSt = new Storage<>(cfg.getInt("StorageMotorSize", 50));
        Storage<Accessory> accSt = new Storage<>(cfg.getInt("StorageAccessorySize", 50));
        Storage<Car> carSt = new Storage<>(cfg.getInt("StorageAutoSize", 20));
        FactoryLogger logger = new FactoryLogger("factory.log", cfg.getBoolean("LogSale", true));
        int workersCount = cfg.getInt("Workers", 5);
        ThreadPool pool = new ThreadPool(workersCount);
        List<BodySupplier> bodySuppliers = new ArrayList<>();
        List<MotorSupplier> motorSuppliers = new ArrayList<>();
        List<AccessorySupplier> accSuppliers = new ArrayList<>();
        List<Dealer> dealers = new ArrayList<>();
        BodySupplier bs = new BodySupplier(bodySt, 200);
        bodySuppliers.add(bs);
        bs.start();
        MotorSupplier ms = new MotorSupplier(motorSt, 200);
        motorSuppliers.add(ms);
        ms.start();
        int accCount = cfg.getInt("AccessorySuppliers", 3);
        for(int i=0; i<accCount; i++) {
            AccessorySupplier sup = new AccessorySupplier(accSt, 300);
            accSuppliers.add(sup);
            sup.start();
        }
        Controller ctrl = new Controller(carSt, bodySt, motorSt, accSt, pool, 5);
        ctrl.start();
        int dealerCount = cfg.getInt("Dealers", 5);
        for (int i = 1; i <= dealerCount; i++) {
            Dealer d = new Dealer(i, carSt, 1500, logger);
            dealers.add(d);
            d.start();
        }
        new FactoryGUI(bodySt, motorSt, accSt, carSt, pool, bodySuppliers, motorSuppliers, accSuppliers, dealers);
    }
}