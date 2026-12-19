package factory.abstractfactory;

public class FrozenClams implements Clams {
    @Override
    public void createClams() {
        System.out.println("FrozenClams createClams");
    }
}
