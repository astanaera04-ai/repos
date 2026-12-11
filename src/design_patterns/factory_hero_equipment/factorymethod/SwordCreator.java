package design_patterns.factory_hero_equipment.factorymethod;

public class SwordCreator extends WeaponCreator {

    @Override
    public Weapon createWeapon() {
        return new Sword();
    }
}