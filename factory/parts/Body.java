package factory.parts;

public class Body {
    private static int counter = 0;
    private final int id;

    public Body() {
        this.id = ++counter;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Body-" + id;
    }
}
