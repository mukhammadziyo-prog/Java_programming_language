package Java_Anonymous.test;

class Dog{
    public void speak(){
        System.out.println("Dog goes * Wouf *");
    }
}

public class Main{
    public static void main(String[] args){
        Dog dog1 = new Dog();
        Dog dog2 = new Dog(){
            @Override
            public void speak(){
                System.out.println("Scooby Dou says *Ruh Ruh*");
            }
        };
        Dog dog3 = new Dog(){
            @Override
            public void speak(){
                System.out.println("Rex say Gav Gav");
            }
        };

        dog1.speak();
        dog2.speak();
        dog3.speak();

    }
}