package command;

public class CeilingFan {
    String name;

    public CeilingFan(String name) {
        this.name = name;
    }

    public void on() {
        System.out.println("CeilingFan is on: " + this.name);
    }

    public void off() {
        System.out.println("CeilingFan is off: " + this.name);
    }
}
