package factory.suppliers;
import factory.storage.Storage;
import factory.parts.Body;
public class BodySupplier extends Supplier<Body> {
    public BodySupplier(Storage<Body> storage, long delay) {
        super(storage, delay);
    }

    @Override
    protected Body createItem() {
        return new Body();
    }   
}
