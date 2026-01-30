package com.game;

public class BattleQuestGame {

    public static void main(String[] args) {

        GameCharacter[] characters = new GameCharacter[] {
                new Warrior("Arjun", 100, 5, 80),
                new Mage("Ishani", 80, 6, 120),
                new Archer("Veer", 90, 5, 30),
                new EliteWarrior("Raghav", 150, 10, 120, "Dragon Blade")
        };

        System.out.println("=== BattleQuest Begins ===\n");

        for (GameCharacter gc : characters) {
            gc.displayInfo();
            gc.attack();     
            gc.defend();
            System.out.println();
        }

        System.out.println("=== Overloaded Attacks Demo ===");
        characters[0].attack("Axe");
        characters[1].attack(50);
    }
}
