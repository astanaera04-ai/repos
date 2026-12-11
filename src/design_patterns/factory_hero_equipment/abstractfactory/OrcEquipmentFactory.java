package design_patterns.factory_hero_equipment.abstractfactory;

import design_patterns.factory_hero_equipment.factorymethod.Weapon;

public class OrcEquipmentFactory implements EquipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new OrcAxe();
    }

    @Override
    public Armor createArmor() {
        return new OrcPlateArmor();
    }
}
