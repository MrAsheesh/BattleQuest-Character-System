package com.game;

public class GameCharacter {

    protected String name;
    protected int health;
    protected int level;

    public GameCharacter(String name, int health, int level) {
        this.name = name;
        this.health = health;
        this.level = level;
    }

    public void attack() {
        System.out.println(name + " performs a basic attack.");
    }

    public void attack(String weapon) {
        System.out.println(name + " attacks using " + weapon + ".");
    }

    public void attack(int powerLevel) {
        System.out.println(name + " attacks with power level " + powerLevel + ".");
    }

    public void defend() {
        System.out.println(name + " defends against the attack.");
    }

    public void displayInfo() {
        System.out.println("Name: " + name +
                           ", Health: " + health +
                           ", Level: " + level);
    }
}
