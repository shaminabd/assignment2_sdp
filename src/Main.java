import abstract_factory.WarriorClient;
import abstract_factory.warrior_equipment_factory.EuropeanEquipmentFactory;
import abstract_factory.warrior_equipment_factory.JapaneseEquipmentFactory;
import abstract_factory.warrior_equipment_factory.WarriorEquipmentFactory;
import regular_factory.warrior_factory.WarriorFactory;
import regular_factory.warriors.Warrior;

public class Main {
    public static void main(String[] args) {
        System.out.println("~Regular Factory Pattern~");
        WarriorFactory warriorFactory = new WarriorFactory();
        Warrior warrior1 = warriorFactory.getWarrior("BATYR");
        Warrior warrior2 = warriorFactory.getWarrior("NINJA");
        warrior1.strike();
        warrior2.strike();

        System.out.println();
        System.out.println();
        System.out.println("~Abstract Factory Pattern~");
        System.out.println("This is a  Knight:");
        WarriorEquipmentFactory europeanFactory = new EuropeanEquipmentFactory();
        WarriorClient europeanWarrior = new WarriorClient(europeanFactory);
        europeanWarrior.getReadyForRealBattle();
        System.out.println();
        System.out.println("This is a Samurai:");
        WarriorEquipmentFactory japaneseFactory = new JapaneseEquipmentFactory();
        WarriorClient japaneseWarrior = new WarriorClient(japaneseFactory);
        japaneseWarrior.getReadyForRealBattle();
    }
}