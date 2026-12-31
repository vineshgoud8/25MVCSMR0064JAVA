package week1;


class chatbandar{
    int puri;
    int katlet;
    void purimaking(){
        System.out.println(puri);

    }
    public void katletmaking() {
        System.out.println(katlet);
    }
}


public class panipuri {
    public static void main(String[] args){
        chatbandar obj=new chatbandar();
        obj.katletmaking();
        obj.purimaking();
    }

}

