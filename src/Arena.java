//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Arena {
    public static void main(String[] args) {
        // 1. Setup
        Rogue bilbo = new Rogue("Bilbo");
        Warrior conan = new Warrior("Conan");
        Mage loki = new Mage("Loki");

        // Give the Rogue a huge advantage (Cursed Dagger)
        Weapon cursedDagger = new CursedWeapon("Soul Eater", 30);
        bilbo.equip(cursedDagger);
        HealthPotion potion = new HealthPotion(30);


        System.out.println("--- TEST START ---");

        // 2. Run the attack 5 times to prove randomness
        for (int i = 1; i <= 5; i++) {
            System.out.println("\n[Turn " + i + "]");

//            Health
            System.out.printf("Bilbo health -> %s%n", bilbo.getHealth());
            System.out.printf("Conan health -> %s%n", conan.getHealth());
            System.out.printf("Loki health -> %s%n", loki.getHealth());

            // Should take 10 recoil damage (Curse)
            // Should deal EITHER ~55 damage (Normal) OR ~165 damage (Crit)
            bilbo.attack(conan);
            bilbo.attack(loki);
            loki.usePotion(potion);
            conan.attack(bilbo);
            conan.attack(loki);
            loki.usePotion(potion);
            loki.attack(bilbo);
            loki.attack(conan);


            // Heal Conan so he survives to the next test turn
            conan.setHealth(100);
        }
}}