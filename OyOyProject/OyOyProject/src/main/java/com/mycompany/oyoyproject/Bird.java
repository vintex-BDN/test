package com.mycompany.oyoyproject;

public class Bird extends Animal {
    boolean canFly;
    
    public Bird(String name, String species, int age, boolean canFly) {
        super(name, species, age);
        this.canFly = canFly;
    }

    void eat() {
        System.out.println(getName() + " eats insects.");
    }
    
    void move() {
        System.out.println(getName() + " walks with 2 legs");
    }
    
    void move(String direction) {
        System.out.println(getName() + " walks " + direction + " using 2 legs");
    }
    
    final void fly() {
        if (canFly) {
            System.out.println(getName() + " is flying");
        } else {
            move();
        }
    }
    
}
