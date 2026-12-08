package strategy;

public class King extends Character {
    King () {
        this.weaponBehavior = new SwordBehavior();
    }
}
