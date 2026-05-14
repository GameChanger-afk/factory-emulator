package factory.parts;

public class Car {
    private static int idCounter = 0;
    private int id;

    private Body body;
    private Motor motor;
    private Accessory accessory;

    public Car(Body body, Motor motor, Accessory accessory) {
        this.id = ++idCounter;
        this.body = body;
        this.motor = motor;
        this.accessory = accessory;
    }

    public int getId() {
        return id;
    }
    public Body getBody() {
        return body;
    }   
    public Motor getMotor() {
        return motor;
    }   
    public Accessory getAccessory() {
        return accessory;
    }
    @Override
    public String toString() {
        return "Auto-" + id;
    }
}
