package week1.programs;

class cricket{
    int overs;

    void bowling(){
        System.out.println("bumrah is bowling"+overs);
    }
}

public class cricketexample {
    public static void main(String[] args){
        cricket obj=new cricket();
        obj.overs=20;
        obj.bowling();
    }
}
