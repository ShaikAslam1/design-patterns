package strategy;

import java.util.Scanner;

public class StrategyDesignPattern {
    public static void main(String[] args) {
        System.out.println("Strategy Design Pattern");
        System.out.println("Please enter any of: King, Queen, Knight, Troll");
        System.out.print("Enter the character: ");

        try (Scanner sc = new Scanner(System.in)) {
            String role = sc.next().toLowerCase();
            Character character = switch (role) {
                case "king" -> new King();
                case "queen" -> new Queen();
                case "knight" -> new Knight();
                case "troll" -> new Troll();
                default -> {
                    System.out.println("Accepted values: King, Queen, Knight, Troll");
                    yield null;
                }
            };

            if (character == null) {
                return;
            }
            //character.setWeaponBehavior(defaultWeaponFor(role));
            character.fight();

            System.out.print("Switch weapon to (sword, axe, bow, knife, or none to exit): ");
            String newWeapon = sc.next().toLowerCase();

            WeaponBehavior updatedWeapon = switch (newWeapon) {
                case "sword" -> new SwordBehavior();
                case "axe" -> new AxeBehavior();
                case "bow" -> new BowAndArrowBehavior();
                case "knife" -> new KnifeBehavior();
                default -> null;
            };

            if (updatedWeapon != null) {
                character.setWeaponBehavior(updatedWeapon);
                System.out.println("Switched weapon!");
                character.fight();
            }
        }
    }
//    private static WeaponBehavior defaultWeaponFor(String characterName) {
//        return switch (characterName) {
//            case "king" -> new SwordBehavior();
//            case "queen" -> new BowAndArrowBehavior();
//            case "knight", "troll" -> new KnifeBehavior();
//            default -> null;
//        };
//    }
}
