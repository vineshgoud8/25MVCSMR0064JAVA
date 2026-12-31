package labprograms.abstractemployee05;

abstract  class Employee{
    abstract void display();


}

interface Payable{
    void Salary();
}

class Manager extends Employee implements Payable{

    public void display() {
        System.out.println("Manager Employee");
    }

    public void Salary() {
        System.out.println("Salary:50000");
    }


}
class Developer  extends Employee implements Payable{

    public void display() {
        System.out.println("Developer  Employee");
    }

    public void Salary() {
        System.out.println("Salary:50000");
    }


}
public class main {
    public static void main(String[] args){
        Payable p;

        p=new Manager();
        p.Salary();

        p=new Developer();
        p.Salary();
    }
}
