package factory.factorymethod;

public class ChicagoStyleVeggiePizza extends Pizza {

    ChicagoStyleVeggiePizza() {
        name = "ChicagoStyleVeggiePizza";
        dough = "CV Extra Thick Crust Dough";
        sauce = "CV Plum Tomato Sauce";

        toppings.add("CV Shredded Mozzarella Cheese");
    }

    void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}
