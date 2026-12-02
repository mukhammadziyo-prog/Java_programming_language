package Java_Encapsulation.test2;

public class Main {
    public static void main(String[] args){
        Student student1 = new Student();
        Student student2 = new Student();

        student1.setFirstName("Muhammadziyo");
        student1.setLastName("Niyatov");
        student1.setAge(19);
        student1.setGpa(4.1);

        student1.studentInfo();


        student2.setFirstName("Dilmurod");
        student2.setLastName("Xadjaev");
        student2.setAge(22);
        student2.setGpa(2.7);

        student2.studentInfo();
    }
}