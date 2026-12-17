package week4;


class parent{
    int height(){
        return 6;
    }
}


class child extends parent{
    int height(){
        return 7;
    }
}


public class InheritanceEx {
    public static void main(String[] args){
        child obj=new child();
        System.out.println(obj.height());
    }
}
/*
Inheritance ->
-> Accquring properties and methods from 1 class to other class

Total 5 types of inheritance
1.Single
2.Multi Level
3.Hierachal
4.Hybrid
5.Mutiple
the above 4th and 5th inheritance java doesnt support it
 */
