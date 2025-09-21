package regular_factory.warrior_factory;

import regular_factory.warriors.Batyr;
import regular_factory.warriors.Ninja;
import regular_factory.warriors.Warrior;

public class WarriorFactory {
    public Warrior getWarrior(String warriorType) {
        if (warriorType.equalsIgnoreCase("NINJA")){
            return new Ninja();
        }
        else if (warriorType.equalsIgnoreCase("BATYR")){
            return new Batyr();
        }
        else {
            return null;
        }
    }
}
