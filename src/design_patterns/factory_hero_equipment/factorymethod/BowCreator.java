package design_patterns.factory_hero_equipment.factorymethod;

public class BowCreator extends WeaponCreator {

    @Override
    public Weapon createWeapon() {
        return new Bow();
    }
}
