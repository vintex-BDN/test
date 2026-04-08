package com.mycompany.classtest;

public class ClassTest {

    public static void main(String[] args) {
        Student s1 = new Student("222-115-111", "John Doe", "Sylhet", 18);
        Student s2 = new Student("222-115-112", "Jane Doe", "Dhaka");
        Student students[] = new Student[2];
        students[0] = s1;
        students[1] = s2;
        System.out.println(s2.name);
    }
}
