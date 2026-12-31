package week7;

interface  Payments{
    void pay();
}
class UPI implements Payments{

    @Override
    public void pay() {
        System.out.println("UPI Payment");
    }
}
class Cash implements Payments{

    @Override
    public void pay() {
        System.out.println("Cash Payment");
    }
}
public class InterfaceEx2 {
    public static void main(String[] args){
        Payments obj1=new UPI();
        Payments obj2=new Cash();


        obj1.pay();
        obj2.pay();
    }
}
