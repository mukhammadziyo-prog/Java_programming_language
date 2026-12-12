package Java_Inheritance.Project2.src;

public class Main{
    public static void main(String[]args){
        Student student = new Student("Muhammadziyo" , "Niyatov" , 20 , 4.5 , 1.90,true);
        Student student2 = new Student("Dilmurod" , "Kenjaboyev" , 21 , 4.7 , 170, true);
        Student student3 = new Student("Azim" , "Ahmad" , 20 , 3.3 , 1.91 ,true);

        student.studentInfo();
        student2.studentInfo();
        student3.studentInfo();
        student3.hobbyName();

    }
}