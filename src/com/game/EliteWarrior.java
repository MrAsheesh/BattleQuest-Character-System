package com.game;

public class EliteWarrior extends Warrior {

    private String specialWeapon;

    public EliteWarrior(String name, int health, int level, int strength, String specialWeapon) {
        super(name, health, level, strength);
        this.specialWeapon = specialWeapon;
    }

    @Override
    public void attack() {
        System.out.println("Elite Warrior " + name +
                " attacks using " + specialWeapon + "!");
    }

    public void ultimateMove() {
        System.out.println(name + " uses the ultimate move!");
    }
}
