package Java_Abstract.test;

abstract class Animal{
    protected String name;

    public Animal(String name){
        this.name = name;
    }

    abstract void makeSound();

    void sleep(){
        System.out.println("Animal is sleeping");
    }
}
class Dog extends Animal{
    public Dog(String name){
        super(name);
    }

    @Override
    public void makeSound(){
        System.out.println("Dog says: Woof Woof");
    }
}
public class Main{
    public static void main(String[] args){
        Dog dog = new Dog("Rex");
        dog.makeSound();
        dog.sleep();
    }
}


