package factory.factorymethod;

public class CaliforniaStyleCheesePizza extends Pizza {

    CaliforniaStyleCheesePizza() {
        name = "CaliforniaStyleCheesePizza";
        dough = "CSC Extra Thick Crust Dough";
        sauce = "CSC Plum Tomato Sauce";

        toppings.add("CSC Shredded Mozzarella Cheese");
    }
}
