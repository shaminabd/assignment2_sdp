package abstract_factory;

import abstract_factory.warrior_equipment.warrior.Warrior;
import abstract_factory.warrior_equipment.weapon.Weapon;
import abstract_factory.warrior_equipment_factory.WarriorEquipmentFactory;

public class WarriorClient {
    private Warrior warrior;
    private Weapon weapon;
    
    public WarriorClient(WarriorEquipmentFactory factory) {
        this.warrior = factory.createWarrior();
        this.weapon = factory.createWeapon();
    }
    
    public void getReadyForRealBattle() {
        weapon.cuts();
        warrior.fights();
    }
}
