package factory.abstractfactory;

public class ThinCrustDough implements Dough {
    @Override
    public void createDough() {
        System.out.println("ThinCrustDough createDough");
    }
}
