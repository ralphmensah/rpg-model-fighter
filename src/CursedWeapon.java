public class CursedWeapon extends Weapon{
    public CursedWeapon(String name, int damage) {
        super(name, damage);

    }

    @Override
    public int selfDamage() {
        return 10;
    }
}
