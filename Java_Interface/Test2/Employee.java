package Java_Interface.Test2;

public class Employee extends Person implements Identifiable{
    private int salary;

    public Employee(String first_name ,String last_name , int age , int salary ){
        super(first_name , last_name , age);
        this.salary = salary;
    }

    @Override
    public void getFullInfo(){
        System.out.println(" --- Employee Info ---");
        System.out.println("First Name: " + this.first_name);
        System.out.println("Last Name: " + this.last_name);
        System.out.println("Age: " + this.age);
        System.out.println("Salary: $" + this.salary);
    }

    @Override
    public void getRole(){
        System.out.println("Status: Employee\n");
    }
}