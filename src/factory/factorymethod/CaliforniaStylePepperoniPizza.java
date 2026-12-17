package factory.factorymethod;

public class CaliforniaStylePepperoniPizza extends Pizza {
    CaliforniaStylePepperoniPizza() {
        name = "California Style Pepperoni Pizza";
        dough = "Extra Thick Crust Dough";
        sauce = "Plum Tomato Sauce";

        toppings.add("CSP Mozzarella Cheese");
    }
}
