package Java_super.Test;

public class Student extends Person {
    private double gpa;

    public Student(double gpa) {
        super.name = "Muhammadziyo";
        super.age = 20;

        this.gpa = gpa;
    }
    public void showInfo(){
        System.out.println("Student name: " + super.name);
        System.out.println("Student age: " + super.age);
        System.out.println("Student Gpa: " + this.gpa);
    }
}