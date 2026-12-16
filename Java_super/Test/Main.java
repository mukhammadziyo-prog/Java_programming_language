package Java_super.Test;

public class Main {
    public static void main(String[] args){
        Student student = new Student(3.4);

        System.out.println("Student name: " + student.name);
        System.out.println("Student age: " + student.age);
        student.gpa();
    }
}