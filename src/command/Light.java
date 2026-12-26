package command;

public class Light {

    String name;

    public Light(String name) {
        this.name = name;
    }

    public void on() {
        System.out.println("Light is on: " + this.name);
    }

    public void off() {
        System.out.println("Light is off:  " + this.name);
    }

    public void dim() {
        System.out.println("Light is dim: " + this.name);
    }
}
