package strategy;

public class Troll extends Character {
    Troll () {
        this.weaponBehavior = new AxeBehavior();
    }
}
