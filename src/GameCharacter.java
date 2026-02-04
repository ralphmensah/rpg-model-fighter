import java.util.Optional;

public abstract class GameCharacter {
    private String name;
    private int health;
    private int power;
    private Weapon  weapon;


     public GameCharacter(String name, int health, int power) {
        this.name = name;
        this.health = health;
        this.power = power;
    }

    void attack(GameCharacter target) {
         if(this.weapon != null){
            int inflictDamage = this.weapon.selfDamage();
            if(inflictDamage > 0){
                takeDamage(inflictDamage);
                System.out.printf("Curse Bites %s -%sHP %n", this.getName(),inflictDamage);
            }
         }

         performRoleAttack(target);
    }


    abstract void performRoleAttack(GameCharacter target);



     public void equip(Weapon weapon){
         this.weapon = weapon;
         System.out.printf("%s equipped with %s%n",this.name, weapon.getName());
     }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.getHealth() <= 0) {
            health = 0;
            System.out.println(this.name + " has been defeated");
        }


    }


    public int getPower() {
         int basePower = power;
         if(getWeapon() != null){
            return basePower + getWeapon().getBonusDamage();
         }
        return basePower;
    }

    public void usePotion(HealthPotion  potion){
         if(potion.healAmount + health >= 100){
             setHealth(100);
             System.out.println("Fully Healed");
             return ;
         }
        var healAmt = health+potion.healAmount;
        setHealth(healAmt);
        System.out.printf("Healed + %s%n",healAmt);
    }


    public Weapon getWeapon() {
        return weapon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    protected void setHealth(int health) {
         this.health = health; }

    public int getHealth() {
        return health;
    }
}
