package com.mycompany.fifthlecture;

public class Student {
    private String name, address;
    private double marksInOOP;
    private String gradeInOOP;
    public static String uniName = "Metropolitan University";
    
    public static void printInfo() {
        System.out.println("I am a student of " + uniName);
    }

    public Student(String name, 
            String address, 
            double marksInOOP) {
        this.name = name;
        this.address = address;
        this.marksInOOP = marksInOOP;
        calculateGrade();
    }
    
    private void calculateGrade() {
        if (marksInOOP >= 80) gradeInOOP = "A+";
        else if (marksInOOP >= 75) gradeInOOP = "A";
        else if (marksInOOP >= 70) gradeInOOP = "A-";
        else if (marksInOOP >= 65) gradeInOOP = "B+";
        else if (marksInOOP >= 60) gradeInOOP = "B";
        else gradeInOOP = "F";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getMarksInOOP() {
        return marksInOOP;
    }

    public void setMarksInOOP(double marksInOOP) {
        this.marksInOOP = marksInOOP;
    }

    public String getGradeInOOP() {
        return gradeInOOP;
    }
    public void showgrade(){
        System.out.println(this.getGradeInOOP());
    }
    
    
}
