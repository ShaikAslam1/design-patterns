package decorator;

public class DarkRoast extends Beverage {

    DarkRoast() {
        description = "Dark Roast";
    }

    @Override
    public double cost() {
        return .99;
    }
}
