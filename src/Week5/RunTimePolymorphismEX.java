package Week5;

class aadad{
    void laddu(){
        System.out.println("His Das is Won");
    }
}

class aa extends  aadad{
    void laddu(){
        System.out.println("AA Won");
    }
    void junka(){
        System.out.println("JUMKA ");
    }
}

public class RunTimePolymorphismEX {
    public  static  void main(String[] args){
 //       aadad obj=new aadad();
        aa  objj=new aa();
        aadad obj=new aa();
        obj.laddu();
        objj.junka();
    }
}
/*
aadad obj=new aa();
Reference     Actual Object
 */