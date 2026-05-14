package factory.suppliers;
import factory.storage.Storage;
import factory.parts.Motor;
public class MotorSupplier extends Supplier<Motor> {
    public MotorSupplier(Storage<Motor> storage, long delay) {
        super(storage, delay);
    }

    @Override
    protected Motor createItem() {
        return new Motor();
    }   
}