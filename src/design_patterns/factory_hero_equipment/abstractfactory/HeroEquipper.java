package design_patterns.factory_hero_equipment.abstractfactory;

import design_patterns.factory_hero_equipment.factorymethod.Weapon;

public class HeroEquipper {

    public String equip(EquipmentFactory factory) {
        Weapon weapon = factory.createWeapon();
        Armor armor = factory.createArmor();
        return "Equipped with " + weapon.getName() + " (" + weapon.attack() + ") and "
                + armor.getName() + " [defense " + armor.getDefenseRating() + "]";
    }
}