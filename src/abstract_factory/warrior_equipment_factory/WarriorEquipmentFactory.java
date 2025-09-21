package abstract_factory.warrior_equipment_factory;

import abstract_factory.warrior_equipment.warrior.Warrior;
import abstract_factory.warrior_equipment.weapon.Weapon;

public interface WarriorEquipmentFactory {
    Warrior createWarrior();
    Weapon createWeapon();
}
