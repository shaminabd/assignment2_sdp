package abstract_factory.warrior_equipment.warrior;

public class Knight implements Warrior {
    @Override
    public void fights() {
        System.out.println("Knight fights with honor");
    }
}