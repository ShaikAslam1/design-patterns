package strategy;

public class Queen extends Character {
    Queen () {
        this.weaponBehavior = new BowAndArrowBehavior();
    }
}
