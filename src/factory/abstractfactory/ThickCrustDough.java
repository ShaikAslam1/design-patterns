package factory.abstractfactory;

public class ThickCrustDough implements Dough {
    @Override
    public void createDough() {
        System.out.println("creating ThickCrustDough");
    }
}
