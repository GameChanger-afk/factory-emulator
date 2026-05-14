package factory.parts;

public class Motor {
    private static int counter = 0;
    private final int id;

    public Motor() {
        this.id = ++counter;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Motor-" + id;
    }
}