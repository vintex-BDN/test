/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oyoyproject;

/**
 *
 * @author student
 */
public class Dragon extends Bird {
    double fireCapacity;

    public Dragon(String name, String species, int age, boolean canFly, double fireCapacity) {
        super(name, species, age, canFly);
        this.fireCapacity = fireCapacity;
    }
    
    void breatheFire() {
        System.out.println(getName() + " is breathing fire");
        fireCapacity--;
    }
}
