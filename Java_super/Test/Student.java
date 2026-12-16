package Java_super.Test;

public class Student extends Person {
    private double gpa;

    public Student(double gpa) {
        super.name = "Muhammadziyo";
        super.age = 20;

        this.gpa = gpa;
    }
    public void gpa(){
        System.out.println("Student Gpa: " + this.gpa);
    }
}