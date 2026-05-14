package factory.parts;

public class Accessory {
    private static int counter = 0;
    private final int id;

    public Accessory() {
        this.id = ++counter;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Accessory-" + id;
    }
}
