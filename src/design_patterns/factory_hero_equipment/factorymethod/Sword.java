package design_patterns.factory_hero_equipment.factorymethod;

public class Sword implements Weapon {

    @Override
    public String getName() {
        return "Sword";
    }

    @Override
    public String attack() {
        return "slashes fiercely at close range";
    }
}