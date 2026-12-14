package Java_Polymorphism.Project1;

class Animal{
    public void animalCanSleep(){
        System.out.println("Animal Can Sleep");
    }
}

class Cat extends Animal {
    @Override
    public void animalCanSleep(){
        System.out.println("Cat is Sleeping");
    }
}

class Dog extends Animal{
    @Override
    public void animalCanSleep(){
        System.out.println("Dog is Sleeping");
    }
}


public class Main{
    public static void main(String[] args){
        Animal cat = new Cat();
        Animal dog = new Dog();

        dog.animalCanSleep();
        cat.animalCanSleep();
    }
}
