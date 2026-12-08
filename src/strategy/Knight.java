package strategy;

public class Knight extends Character {
    Knight() {
        this.weaponBehavior = new KnifeBehavior();
    }
}
