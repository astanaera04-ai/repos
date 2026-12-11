package design_patterns.factory_hero_equipment.abstractfactory;

import design_patterns.factory_hero_equipment.factorymethod.Weapon;

public class OrcAxe implements Weapon {

    @Override
    public String getName() {
        return "Orc Battle Axe";
    }

    @Override
    public String attack() {
        return "delivers a brutal, heavy chop";
    }
}
