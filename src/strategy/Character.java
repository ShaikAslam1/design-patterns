package strategy;

public abstract class Character {
    protected WeaponBehavior weaponBehavior;

    public void setWeaponBehavior(WeaponBehavior weaponBehavior) {
        this.weaponBehavior = weaponBehavior;
    }

    public void fight() {
        if (weaponBehavior == null) {
            System.out.print("has no weapon equipped");
            return;
        }
        System.out.print("fighting ... ");
        weaponBehavior.useWeapon();
    }
}
