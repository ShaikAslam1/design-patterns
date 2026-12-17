package factory.factorymethod;

public class CaliforniaStyleVeggiePizza extends Pizza {

    CaliforniaStyleVeggiePizza() {
        name = "California Style Veggie";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";

        toppings.add("CSV Mozzarella Cheese");
    }
}
