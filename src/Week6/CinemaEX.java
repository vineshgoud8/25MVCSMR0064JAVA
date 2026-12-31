package Week6;

abstract class Edocinema{
    abstract void AvatarTechnology();
}

class Avatar extends Edocinema{

    @Override
    void AvatarTechnology() {
        System.out.println("I know Avatar Technology");
    }
}
public class CinemaEX {
    public static void main(String[] args){
        Edocinema obj=new Avatar();
        obj.AvatarTechnology();
    }
}
