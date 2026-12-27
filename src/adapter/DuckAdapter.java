package adapter;

/*
Let’s say we also need an Adapter that converts a Duck to a
Turkey. Let’s call it DuckAdapter. Write that class:
 */
public class DuckAdapter implements Turkey {

    Duck duck;

    public DuckAdapter(Duck duck) {
        this.duck = duck;
    }

    @Override
    public void gobble() {
        duck.quack();
    }

    @Override
    public void fly() {
        duck.fly();
    }
}
