package abstract_factory.warrior_equipment_factory;

import abstract_factory.warrior_equipment.warrior.Knight;
import abstract_factory.warrior_equipment.warrior.Warrior;
import abstract_factory.warrior_equipment.weapon.Sword;
import abstract_factory.warrior_equipment.weapon.Weapon;

public class EuropeanEquipmentFactory implements WarriorEquipmentFactory {
    @Override
    public Warrior createWarrior() {
        return new Knight();
    }
    
    @Override
    public Weapon createWeapon() {
        return new Sword();
    }
}
