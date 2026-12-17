package factory.factorymethod;

public class NYStyleVeggiePizza extends Pizza {

    NYStyleVeggiePizza() {
        name = "NYStyleVeggiePizza";
        dough = "Veggie Thin Crust Dough";
        sauce = "Veggie Marinara Sauce";

        toppings.add("Veggie Grated Reggiano Cheese");
    }
}
