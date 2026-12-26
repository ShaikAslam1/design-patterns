package command;

public class CeilingFan {
    String location;

    public static final int HIGH = 3;
    public static final int MEDIUM = 2;
    public static final int LOW = 1;
    public static final int OFF = 0;
    int speed;

    public CeilingFan(String location) {
        this.location = location;
        speed = OFF;
    }

    public void high() {
        speed = HIGH;
    }

    public void medium() {
        speed = MEDIUM;
    }

    public void low() {
        speed = LOW;
    }

    public void on() {
        System.out.println("CeilingFan is on: " + this.location + " speed: " + this.speed);
    }

    public void off() {
        speed = OFF;
        System.out.println("CeilingFan is off: " + this.location);
    }

    public int getSpeed() {
        return speed;
    }
}
