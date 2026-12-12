package Java_Inheritance.Project2.src;


class StudentInfo{
    String firstName;
    String lastName;
    int age;
    double grade;
    double height;

    public void studentInfo(){
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Height: " + height);
        
    }
}

abstract class Hobby extends StudentInfo{
    abstract void hobbyName();
}

class Student extends Hobby{
    private boolean university;
    public Student(String firstName , String lastName , int age , double grade , double height ,boolean university){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.grade = grade;
        this.height = height;
        this.university = university;

    }

    @Override
    public void studentInfo(){
        System.out.println("\n--- Student Info ---");
        super.studentInfo();
        if(university){
            System.out.println("Status: Student");
        } else {
            System.out.println("Status: Not Student");
        }

    }
    @Override
    void hobbyName(){
        System.out.println("Enter your hobby: ");
    }
}
