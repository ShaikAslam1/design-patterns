package factory.factorymethod;

public class NYStyleClamPizza extends Pizza {
    NYStyleClamPizza() {
        name = "NYStyleClamPizza";
        dough = "Clam Thin Crust Dough";
        sauce = "Clam Marinara Sauce";

        toppings.add("Clam Grated Reggiano Cheese");
    }
}
