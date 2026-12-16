package Java_Interface.Test2;

public class Main{
    public static void main(String[] args){

        Student student = new Student("Alice" , "Laura" , 21 , 2.5);
        Employee employee = new Employee("Joni" , "Kendi" , 30 , 6000);

        student.getFullInfo();
        student.getRole();

       employee.getFullInfo();
       employee.getRole();


    }
}