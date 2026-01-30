package com.game;

public class Archer extends GameCharacter {

    private int arrows;

    public Archer(String name, int health, int level, int arrows) {
        super(name, health, level);
        this.arrows = arrows;
    }

    @Override
    public void attack() {
        System.out.println("Archer " + name + " shoots arrows!");
    }

    public void rapidShot() {
        System.out.println(name + " performs rapid shot!");
    }
}
