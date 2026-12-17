package factory.factorymethod;

public class ChicagoStyleClamPizza extends Pizza {

    ChicagoStyleClamPizza() {
        name = "Chicago Style Clam Pizza";
        dough = "CC Extra Thick Crust Dough";
        sauce = "CC Plum Tomato Sauce";

        toppings.add("CC Shredded Mozzarella Cheese");
    }

    void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}
