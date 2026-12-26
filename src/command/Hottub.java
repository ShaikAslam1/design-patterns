package command;

public class Hottub {

    public int temperature;

    public Hottub() {
        this.temperature = 25;
    }

    public void on() {
        System.out.println("Hottub On");
    }

    public void off() {
        System.out.println("Hottub Off");
    }

    public void circulate() {
        System.out.println("Hottub Circulate");
    }

    public void jetsOn() {
        System.out.println("Hottub Jets On");
    }

    public void jetsOff() {
        System.out.println("Hottub Jets Off");
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("Hottub Temperature set to " + temperature);
    }
}
