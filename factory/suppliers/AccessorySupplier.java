package factory.suppliers;
import factory.storage.Storage;
import factory.parts.Accessory;
public class AccessorySupplier extends Supplier<Accessory> {
    public AccessorySupplier(Storage<Accessory> storage, long delay) {
        super(storage, delay);
    }

    @Override
    protected Accessory createItem() {
        return new Accessory();
    }   
}
