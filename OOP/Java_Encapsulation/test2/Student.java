package Java_Encapsulation.test2;

import Extends.StudentInfo;

public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private double gpa;

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String newName){
        this.firstName = newName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String newLastName){
        this.lastName = newLastName;
    }

    public int getAge(){
        return age;
    }

    public double getGpa(){
        return gpa;
    }

    public void setAge(int newAge){
        this.age = newAge;
    }

    public void setGpa(double newGpa){
        this.gpa = newGpa;
    }

    public void studentInfo(){
        System.out.println("\n --- Student Info ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
    }
}