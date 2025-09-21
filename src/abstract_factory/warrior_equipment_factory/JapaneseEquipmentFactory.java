package abstract_factory.warrior_equipment_factory;

import abstract_factory.warrior_equipment.warrior.Samurai;
import abstract_factory.warrior_equipment.warrior.Warrior;
import abstract_factory.warrior_equipment.weapon.Katana;
import abstract_factory.warrior_equipment.weapon.Weapon;

public class JapaneseEquipmentFactory implements WarriorEquipmentFactory {
    @Override
    public Warrior createWarrior() {
        return new Samurai();
    }
    
    @Override
    public Weapon createWeapon() {
        return new Katana();
    }
}
