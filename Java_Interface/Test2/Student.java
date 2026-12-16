package Java_Interface.Test2;

public class Student extends Person implements Identifiable{
    private double gpa;

    public Student(String first_name , String last_name , int age , double gpa){
        super(first_name , last_name , age);
        this.gpa = gpa;
    }

    @Override
    public void getFullInfo(){
        System.out.println(" --- Student Info ---");
        System.out.println("First Name: " + this.first_name);
        System.out.println("Last Name: " + this.last_name);
        System.out.println("Age: " + this.age);
        System.out.println("GPA: " + this.gpa);
    }

    @Override
    public void getRole(){
        System.out.println("Status: Student\n");
    }
}