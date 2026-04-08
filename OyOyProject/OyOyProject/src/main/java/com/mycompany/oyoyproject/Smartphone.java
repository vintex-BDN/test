/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oyoyproject;

/**
 *
 * @author student
 */
public class Smartphone implements Phone, Camera{

    @Override
    public void call(String number) {
        System.out.println("Calling " + number);
    }

    @Override
    public void takePhoto() {
        System.out.println("Took photo with 200 MP Camera");
    }
    
}
