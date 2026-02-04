public class GameCharacterTest {
    private static int testsRun = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        // Run all tests
        run("getPower_withoutWeapon_returnsBasePower", GameCharacterTest::getPower_withoutWeapon_returnsBasePower);
        run("getPower_withWeapon_includesBonus", GameCharacterTest::getPower_withWeapon_includesBonus);
        run("equip_setsWeapon_andAffectsPower", GameCharacterTest::equip_setsWeapon_andAffectsPower);
        run("usePotion_capsAt100_andIncreasesHealth", GameCharacterTest::usePotion_capsAt100_andIncreasesHealth);
        run("cursedWeapon_appliesSelfDamage_beforeAttack", GameCharacterTest::cursedWeapon_appliesSelfDamage_beforeAttack);
        run("warrior_heal_increasesBy10_andCapsAt100", GameCharacterTest::warrior_heal_increasesBy10_andCapsAt100);
        run("mage_attack_consumesManaAndDealsTriple_whenEnoughMana", GameCharacterTest::mage_attack_consumesManaAndDealsTriple_whenEnoughMana);
        run("mage_attack_staffHit_whenNoMana", GameCharacterTest::mage_attack_staffHit_whenNoMana);
        run("rogue_attack_dealsEitherNormalOrCritDamage", GameCharacterTest::rogue_attack_dealsEitherNormalOrCritDamage);
        run("takeDamage_doesNotGoBelowZero", GameCharacterTest::takeDamage_doesNotGoBelowZero);

        // Summary
        System.out.println("--- TEST SUMMARY ---");
        System.out.println("Tests run: " + testsRun);
        System.out.println("Tests failed: " + testsFailed);
        if (testsFailed > 0) {
            throw new AssertionError("Some tests failed: " + testsFailed);
        }
    }

    // Test implementations
    static void getPower_withoutWeapon_returnsBasePower() {
        Warrior w = new Warrior("Conan");
        assert w.getPower() == 15 : "Base power should be 15 for Warrior without weapon";
    }

    static void getPower_withWeapon_includesBonus() {
        Warrior w = new Warrior("Conan");
        Weapon sword = new Weapon("Iron Sword", 5);
        w.equip(sword);
        assert w.getPower() == 20 : "Power should include weapon bonus (15 + 5)";
    }

    static void equip_setsWeapon_andAffectsPower() {
        Rogue r = new Rogue("Bilbo");
        assert r.getWeapon() == null : "Precondition: no weapon equipped";
        Weapon dagger = new Weapon("Dagger", 10);
        r.equip(dagger);
        assert r.getWeapon() == dagger : "Weapon should be set on equip";
        assert r.getPower() == 15 : "Rogue base 5 + 10 from weapon = 15";
    }

    static void usePotion_capsAt100_andIncreasesHealth() {
        Warrior w = new Warrior("Conan");
        w.takeDamage(50); // health = 50
        assert w.getHealth() == 50 : "Precondition: health should be 50";
        HealthPotion potion = new HealthPotion(60);
        w.usePotion(potion); // should cap at 100
        assert w.getHealth() == 100 : "Health should cap at 100";

        // Also test partial heal below cap
        w.takeDamage(20); // -> 80
        HealthPotion small = new HealthPotion(10); // -> 90
        w.usePotion(small);
        assert w.getHealth() == 90 : "Health should increase by potion amount when below cap";
    }

    static void cursedWeapon_appliesSelfDamage_beforeAttack() {
        Rogue attacker = new Rogue("Bilbo");
        int startHealth = attacker.getHealth();
        GameCharacter target = new Warrior("Conan");
        Weapon cursed = new CursedWeapon("Soul Eater", 30);
        attacker.equip(cursed);

        attacker.attack(target);
        // Attacker should have taken 10 self damage regardless of crit outcome
        assert attacker.getHealth() == startHealth - 10 : "Cursed weapon should inflict 10 self-damage before attack";
    }

    static void warrior_heal_increasesBy10_andCapsAt100() {
        Warrior w = new Warrior("Conan");
        w.takeDamage(20); // -> 80
        w.heal(); // +10 -> 90
        assert w.getHealth() == 90 : "Warrior heal should add 10";
        w.heal(); // +10 -> 100
        assert w.getHealth() == 100 : "Warrior heal should cap at 100";
        w.heal(); // stay 100
        assert w.getHealth() == 100 : "Health remains at cap after heal";
    }

    static void mage_attack_consumesManaAndDealsTriple_whenEnoughMana() {
        Mage mage = new Mage("Loki");
        GameCharacter target = new Warrior("Conan");
        int targetStart = target.getHealth();

        // Mage power is 10, triple is 30
        mage.attack(target);

        int expectedDamage = 30; // 10 * 3
        int actualDamage = targetStart - target.getHealth();
        assert actualDamage == expectedDamage : "Mage should deal triple damage when mana >= 20";
        assert mage.getMana() == 80 : "Mage should consume 20 mana per attack with spells";
    }

    static void mage_attack_staffHit_whenNoMana() {
        Mage mage = new Mage("Loki");
        GameCharacter target = new Warrior("Conan");
        // Drain mana to 0 using setter
        mage.setMana(0);
        int targetStart = target.getHealth();
        mage.attack(target);
        int damage = targetStart - target.getHealth();
        assert damage == 2 : "Mage without mana should do weak staff hit of 2 damage";
    }

    static void rogue_attack_dealsEitherNormalOrCritDamage() {
        Rogue rogue = new Rogue("Bilbo");
        GameCharacter target = new Warrior("Conan");
        int startHealth = target.getHealth();
        rogue.attack(target);

        int damage = startHealth - target.getHealth();
        int base = rogue.getPower();
        // Either normal (base) or crit (base * 3)
        boolean valid = (damage == base) || (damage == base * 3);
        assert valid : "Rogue damage should be either base or triple on crit. Got: " + damage + ", base: " + base;
    }

    static void takeDamage_doesNotGoBelowZero() {
        Warrior w = new Warrior("Conan");
        w.takeDamage(500);
        assert w.getHealth() == 0 : "Health should not go below 0";
        // Further damage keeps at 0
        w.takeDamage(10);
        assert w.getHealth() == 0 : "Health should remain at 0 after being defeated";
    }

    // Simple runner
    private static void run(String name, Runnable test) {
        testsRun++;
        try {
            test.run();
            System.out.println("[PASS] " + name);
        } catch (AssertionError e) {
            testsFailed++;
            System.out.println("[FAIL] " + name + ": " + e.getMessage());
        } catch (Throwable t) {
            testsFailed++;
            System.out.println("[ERROR] " + name + ": " + t.getClass().getName() + " - " + t.getMessage());
        }
    }

}
