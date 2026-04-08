package com.mycompany.classtest;

public class User {
    public String id, name, address;
    public int age;

    public User(String id, String name, String address, int age) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.age = age;
    }

    public User(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }
    
}
