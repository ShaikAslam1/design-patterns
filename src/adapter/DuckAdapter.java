package adapter;

import java.util.Random;

/*
Let’s say we also need an Adapter that converts a Duck to a
Turkey. Let’s call it DuckAdapter. Write that class:
 */
public class DuckAdapter implements Turkey {

    Duck duck;
    Random random;

    public DuckAdapter(Duck duck) {
        this.duck = duck;
        random = new Random();
    }

    @Override
    public void gobble() {
        duck.quack();
    }

    @Override
    public void fly() {
        if (random.nextInt(5) == 0) {
            duck.fly();
        }
    }
}
