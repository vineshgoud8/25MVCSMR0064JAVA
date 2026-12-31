package week1;

class student {
    int roll=100;
    int age =20;

    void study(){
        System.out.println("student roll no :"+roll);
    }
    void display(){
        System.out.println("student is"+age+"old");
        System.out.println("stuent roll is"+roll);
    }

}
public class w2 {
    public static void main(String[] args){
        student obj=new student();
        obj.display();
        obj.study();

    }
}
