package week4;
class father{
    int assest(){
        return 50000;
    }
}
class son extends father{
    int assest(){
        return  600000;
    }
}
public class AssestsEx {
    public  static void main(String[] args){
        father obj=new father();
        System.out.println(obj.assest());

        System.out.println();
        son objj=new son();
        System.out.println(objj.assest());

    }
}
