package com.game;

public class Warrior extends GameCharacter {

    protected int strength;

    public Warrior(String name, int health, int level, int strength) {
        super(name, health, level);
        this.strength = strength;
    }

    @Override
    public void attack() {
        System.out.println("Warrior " + name + " attacks with sword!");
    }

    public void powerStrike() {
        System.out.println(name + " performs a powerful strike!");
    }
}
