package abstract_factory.warrior_equipment.weapon;

public class Katana implements Weapon {
    @Override
    public void cuts() {
        System.out.println("Katana cuts with precision");
    }
}