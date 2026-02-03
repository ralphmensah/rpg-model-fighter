public class Mage extends GameCharacter {
private int mana;

    public Mage(String name) {
        super(name, 50, 10);
        this.mana = 100;
    }


    @Override
    void performRoleAttack(GameCharacter target) {
        int damage = this.getPower();
        if(this.mana>=20){

            damage = this.getPower() * 3;
            target.takeDamage(damage);
            setMana(getMana() - 20);
            System.out.printf("%s Hits %s  with damage -%s HP with %s mana%n",this.getName(),target.getName(), damage, this.getMana());
        }else {
            target.takeDamage(2);
            System.out.printf("%s Hits %s  with damage -%s HP%n",this.getName(),target.getName(), damage);
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
}
