package design_patterns.factory_hero_equipment.abstractfactory;

import design_patterns.factory_hero_equipment.factorymethod.Weapon;

public class ElfBow implements Weapon {

    @Override
    public String getName() {
        return "Elven Bow";
    }

    @Override
    public String attack() {
        return "fires a silent, precise arrow";
    }
}