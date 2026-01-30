package com.game;

public class Mage extends GameCharacter {

    private int mana;

    public Mage(String name, int health, int level, int mana) {
        super(name, health, level);
        this.mana = mana;
    }

    @Override
    public void attack() {
        System.out.println("Mage " + name + " casts a spell!");
    }

    public void castSpell() {
        System.out.println(name + " casts a fire spell!");
    }
}
