package factory.factorymethod;

public class NYStylePepperoniPizza extends Pizza {

    NYStylePepperoniPizza() {
        name = "NYStylePepperoniPizza";
        dough = "Pepperoni Thin Crust Dough";
        sauce = "pepperoni Marinara Sauce";

        toppings.add("Pepperoni Grated Reggiano Cheese");
    }
}
