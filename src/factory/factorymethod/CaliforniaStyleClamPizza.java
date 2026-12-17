package factory.factorymethod;

public class CaliforniaStyleClamPizza extends Pizza {

    CaliforniaStyleClamPizza() {
        name = "California Style Clam Pizza";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";

        toppings.add("CSCP Mozzarella Cheese");
    }
}
