package week7;

/*
Concrete - Full Implementation
Abstract -No Implementation
 */


interface Flyable{
    void fly();


    default void eat(){
        System.out.println("I know how to eat");
    }
}

class Robo implements Flyable{

    @Override
    public void fly() {
        System.out.println("Robo Can Fly");
    }
}

class PakshiRaja implements Flyable{

    @Override
    public void fly() {

    }
}

public class InterfaceEx {
    public static void main(String[] args){
        Flyable obj1=new Robo();
        Flyable obj2=new PakshiRaja();

        obj1.fly();
        obj2.fly();
    }
}
