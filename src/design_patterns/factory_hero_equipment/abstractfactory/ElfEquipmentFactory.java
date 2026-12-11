package design_patterns.factory_hero_equipment.abstractfactory;

import design_patterns.factory_hero_equipment.factorymethod.Weapon;

public class ElfEquipmentFactory implements EquipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new ElfBow();
    }

    @Override
    public Armor createArmor() {
        return new ElfLeatherArmor();
    }
}