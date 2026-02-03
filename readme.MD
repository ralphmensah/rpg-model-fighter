The Scenario: "CodeOfWar Arena"

You need to build a simple backend engine for a turn-based battle game. The system needs to handle different types of characters who can fight each other. They share some traits but behave differently in combat.

The Requirements

Implement the following architecture to satisfy the four pillars of OOP:

1. Encapsulation (The Base)

Create a class called GameCharacter.

State: It should have private fields for name (String), health (int), and power (int).

Behavior:

It needs a Constructor to set the name, health, and power.

It needs a public method takeDamage(int amount) that reduces health. Logic: Health cannot drop below 0. If it hits 0, print that the character has been defeated.

It needs a getter for name and health (but no setter for health; only damage or healing should change it).

2. Abstraction & Inheritance (The Hierarchy)

Make GameCharacter an abstract class.

You cannot spawn a generic "Character"; you must spawn a specific type.

Define an abstract void attack(GameCharacter target) method. This forces every specific character type to define how they fight.

3. Polymorphism (The Unique Behaviors)

Create two subclasses that extend GameCharacter:

Warrior:

High health, moderate power.

Attack Logic: When a Warrior attacks, they have a 20% chance to land a "Critical Hit" (double damage). Otherwise, they deal normal damage equal to their power.

Mage:

Low health, high power.

Attack Logic: A Mage consumes "Mana" (you will need to add a private mana field to the Mage) to cast spells. If they have no Mana, they do a weak staff hit (2 damage). If they have Mana, they deal massive damage (power * 3).

4. Interfaces (Capabilities)

Create an interface called Healable.

Define a method void heal().

Make the Warrior implement this interface (Warriors can bandage themselves), but the Mage cannot.



Your Mission: Go into your existing GameCharacter class.

Inventory: Add a private field to hold a Weapon object.

The Action: Add a method public void equip(Weapon w). When called, it should save the weapon to that field and print a message like "Thor equipped the Iron Sword!".

The Math (Crucial): Find your getPower() method. It currently just returns power. Change it so that:

If the weapon field is null (empty), return basePower.

If the weapon field has an object, return basePower + weapon.getBonusDamage().

Modeling Hint: This means every subclass (Warrior, Mage) immediately gets stronger without you touching their specific files!

Ticket #3: The Alchemist (Consumables)

The Story: Fights are ending too fast. We need a way for players to prolong the battle. The Alchemist has brewed some potions.

Your Mission: Create a class called HealthPotion.

Data: It needs a healAmount (int).

Integration: Go back to GameCharacter and add a method usePotion(HealthPotion p).

Logic: When used, it should increase the character's health by the potion's amount (but remember not to exceed 100 HP!).

Ticket #4: The Assassin (New Class)

The Story: A new challenger approaches from the shadows. The "Rogue" doesn't have the health of a Warrior or the mana of a Mage. They rely on speed and weapons.

Your Mission: Create the Rogue class extending GameCharacter.

Stats: They are weak. Give them low Health (e.g., 60) and very low Base Power (e.g., 5). They rely on finding a good weapon.

Attack Logic: Override the attack method.

Rogues are deadly. Give them a 50% chance to land a Critical Hit.

If they crit, they deal Triple Damage (getPower() * 3).

Flavor: If they crit, print "STAB!! Rogue hits a vital point!"

Ticket #5: The Cursed Blade (Advanced Challenge)

The Story: The Game Designers want a "High Risk, High Reward" item. A sword that is incredibly powerful, but drains the life of the user every time they swing it.

Your Mission: Create a class CursedWeapon that extends your Weapon class.

The Twist: It needs a method (or logic inside the character?) to handle the curse.

Design Choice: This is tricky. You might need to add a check in GameCharacter.attack(): If my weapon is cursed, I take 5 damage before I attack.

Simpler Alternative: Just make the CursedWeapon have massive damage (e.g., +50), but when you instantiate it, maybe it prints an ominous warning.