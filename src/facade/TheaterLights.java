package facade;

public class TheaterLights {
    int brightness;
    public void dim(int brightness) {
        this.brightness = brightness;
        System.out.println("Theater lights brightness: " + brightness);
    }

    public void on() {
        System.out.println("Theater lights on");
    }
}
