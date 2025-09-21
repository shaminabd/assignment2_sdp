package abstract_factory.warrior_equipment.weapon;

public class Sword implements Weapon {
    @Override
    public void cuts() {
        System.out.println("Sword cuts through armor");
    }
}