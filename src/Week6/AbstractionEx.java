package Week6;

abstract class bhAAi{
    abstract void Actor();
}
class Award extends bhAAi{

    @Override
    void Actor() {
        System.out.println("I Know who will get Award");
    }
}
public class AbstractionEx {
    public static void main(String[] args){
        bhAAi obj=new Award();
        obj.Actor();
    }
}
/*
Abstraction -2 types

abstraction class
interface
Hidding implementation ,showing only essential parts

note :
if there is  1 abstract class or  1 interface
there should be at least 1 class which implements it
 */

/*
=====================================================================================
abstract class

can have instance variables
contain constructor
supports only single inheritance
uses extends keywords
can have abstract or concrete methods
instance and static variable
cannot create object


=====================================================================================
interface


only public static final variable
no constructors
supports suitable inheritance
uses implement keyword

 */