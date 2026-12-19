package factory.abstractfactory;

public abstract class PizzaStore {

    public Pizza orderPizza(String type) {
        Pizza pizza;

        pizza = createPizza(type);

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }

    /*
    Our “factory method” is now
    abstract in PizzaStore.
     */
    /*
    All the responsibility for
    instantiating Pizzas has
    been moved into a method
    that acts as a factory.
     */
    public abstract Pizza createPizza(String type);
}
