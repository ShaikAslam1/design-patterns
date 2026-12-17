package factory.factorymethod;

public class ChicagoStylePepperoniPizza extends Pizza {

    ChicagoStylePepperoniPizza() {
        name = "Chicago Style Pepperoni Pizza";
        dough = "CP Extra Thick Crust Dough";
        sauce = "CP Plum Tomato Sauce";

        toppings.add("CP Shredded Mozzarella Cheese");
    }

    void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}
