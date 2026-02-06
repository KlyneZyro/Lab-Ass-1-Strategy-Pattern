package main;

public class GameApp {
    public static void main(String[] args) {
        
        // 1. Create the Wizard
        // Wizard: Casts spells, uses magic barrier
        Character wizard = new Character(new CastSpell(), new CreateMagic());
        System.out.println("--- Wizard Actions ---");
        wizard.attack();
        wizard.defend();

        // 2. Create the Archer
        // Archer: Shoots arrows, uses dodge
        Character archer = new Character(new ShootArrow(), new Dodge());
        System.out.println("\n--- Archer Actions ---");
        archer.attack();
        archer.defend();

        // 3. Create the Knight
        // Knight: Attacks with sword, uses Shield initially
        Character knight = new Character(new SwingSword(), new Shield());
        System.out.println("\n--- Knight Actions ---");
        knight.attack();
        knight.defend(); // Output: Using a shield

        // The problem says the Knight uses 3 strategies. 
        // With Strategy Pattern, we can switch them dynamically!
        System.out.println(">> Knight changes strategy!");
        knight.setDefenseStrategy(new Dodge());
        knight.defend(); // Output: Dodging
        
        System.out.println(">> Knight changes strategy again!");
        knight.setDefenseStrategy(new CreateMagic());
        knight.defend(); // Output: Creating a magic barrier
    }
}