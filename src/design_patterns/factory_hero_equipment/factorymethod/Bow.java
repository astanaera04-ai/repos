package design_patterns.factory_hero_equipment.factorymethod;

public class Bow implements Weapon {

    @Override
    public String getName() {
        return "Bow";
    }

    @Override
    public String attack() {
        return "shoots an arrow from a distance";
    }
}