package command;

public class GarageDoor {

    public String name;

    public GarageDoor(String name) {
        this.name = name;
    }

    public void up() {
        System.out.println("GarageDoor up: " + this.name);
    }

    public void down() {
        System.out.println("GarageDoor down: " + this.name);
    }
}
