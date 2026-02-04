public class Rogue extends GameCharacter{
    public Rogue(String name) {
        super(name, 60, 5);
    }

    @Override
    void performRoleAttack(GameCharacter target) {
        int damage = this.getPower();
        if(Math.random() < 0.5){
            damage =damage * 3;
            target.takeDamage(damage);
            System.out.printf("STAB!! %s  hits %s 's vital point! 3x%n", this.getName(), target.getName());
            return;
        }
        target.takeDamage(damage);
        System.out.printf("%s Hits %s  with damage -%s HP%n",this.getName(),target.getName(), damage);
    }
}
