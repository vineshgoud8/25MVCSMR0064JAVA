package week4;
class Ammamma{
    void chubby(){
        System.out.println("So Cute");
    }
}
class Amma extends Ammamma{

}
class koduku extends Amma{
    void enginerring(){
        System.out.println(" am Studying Enginnering");
    }
}

public class Family {
    public static void main(String[] args){
        koduku obj=new koduku();
        obj.chubby();
        obj.enginerring();
        /*System.out.println(obj.chubby());*/
    }
}
