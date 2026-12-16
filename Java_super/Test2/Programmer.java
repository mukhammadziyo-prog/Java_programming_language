package Java_super.Test2;

public class Programmer extends Employee {
    private double bonusSalary;

    public Programmer(String name , double salary , double bonusSalary){
        super(name);
        super.salary = salary;  // ASOSIY MAOSHNI OTA CLASS GA BERAMIZ
        this.bonusSalary = bonusSalary;
    }

    @Override
    public void working(){
        super.working(); //    AVVAL OTA CLASS METHODINI ISHGA TUSHURAMIZ
        System.out.println("Programmer is working");
    }
    public void info(){
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
        System.out.println("Bonus Salary: " + this.bonusSalary);
    }
}