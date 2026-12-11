package design_patterns.factory_hero_equipment.factorymethod;

public abstract class WeaponCreator {

    public abstract Weapon createWeapon();

    public String forge() {
        Weapon weapon = createWeapon();
        return "Forged a " + weapon.getName() + " - it " + weapon.attack() + ".";
    }
}