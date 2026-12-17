package week4;
class mom{
    int height(){
        return 6;
    }
    void assests(){
        System.out.println("I have 4 acres of land,2cars,2villas");
    }

}
class sister extends mom{
    int height(){
        return 7;
    }
    void assests(){
        System.out.println("sister can  take  3 acres of land,1 car,2 villa");
    }

}
class brother extends mom{
    int height(){
        return 8;
    }
    void  assests(){
        System.out.println("I have 1 acres of land,1 car ");
    }

}

public class HieracEx {
    public static void main(String[] args){
        mom obj=new mom();
        System.out.println(obj.height());
        obj.assests();

        System.out.println();

        sister objj=new sister();
        System.out.println(objj.height());
        objj.assests();

        System.out.println();

        brother objjj=new brother();
        System.out.println(objjj.height());
        objjj.assests();

    }
}
