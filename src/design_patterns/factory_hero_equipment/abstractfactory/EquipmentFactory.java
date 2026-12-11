package design_patterns.factory_hero_equipment.abstractfactory;

import design_patterns.factory_hero_equipment.factorymethod.Weapon;

public interface EquipmentFactory {
    Weapon createWeapon();
    Armor createArmor();
}