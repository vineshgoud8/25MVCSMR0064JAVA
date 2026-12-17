package Week5;

class sherni{
    void eatingname(){
        System.out.println("Sherni Won");
    }

}
class pulibidda extends sherni{
    void eatingname(){
        System.out.println("PUliBidda Won");
    }
}

class puliChinnabidda extends pulibidda{
    void eatingname(){
        System.out.println("PuliChinnaBidda Won");
    }
    void ludoGame(){
        System.out.println("PuliChinnaBidda Won LudoGame");
    }
}
public class TigerFamilyEX {
    public static void main(String[] args){
//        sherni obj=new pulibidda();
        sherni obj1=new puliChinnabidda();
        obj1.eatingname();

    }
}
