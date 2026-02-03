import java.io.Serializable;

public class Warrior extends   GameCharacter implements Healable{

    public Warrior(String name) {
        super(name, 100, 15);
    }

    @Override
    void performRoleAttack(GameCharacter target) {
        var damage = this.getPower();
        double chance = 0.20;
        if(Math.random() < chance){
            damage =damage * 2;
            target.takeDamage(damage);
            System.out.println("Critical Hit 2x");
            System.out.printf("%s Hits %s Critical Hit 2x%n",this.getName(),target.getName());
            return;
        }
        target.takeDamage(damage);
        System.out.printf("%s Hits %s  with damage -%s HP%n",this.getName(),target.getName(), damage);
    }

    @Override
    public void heal() {
        int currentHealth = this.getHealth();
        int healPoint = 10;
        if(currentHealth + healPoint > 100){
            this.setHealth(100);
            System.out.println("Fully Healed");
        }else{
            this.setHealth(this.getHealth() + healPoint);
            System.out.println(this.getName() + " bandages wounds - +"+ healPoint+"HP");
        }

    }
}
