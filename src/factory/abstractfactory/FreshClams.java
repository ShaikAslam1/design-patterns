package factory.abstractfactory;

public class FreshClams implements Clams {
    @Override
    public void createClams() {
        System.out.println("FreshClams created");
    }
}
