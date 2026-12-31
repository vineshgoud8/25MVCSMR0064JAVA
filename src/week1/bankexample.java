package week1.programs;

class bank{
    int amount;
    int withdraw;

    void deposit(int a ){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
    void withdraw(int a , int b){
        this.amount=a;
        this.withdraw=b;
        System.out.println("amount withdrawn"+" "+ (a-b));


    }
}

public class bankexample {
    public static void main(String[] args){
        bank obj=new bank();;
        obj.withdraw(1000,500);
        obj.checkbalance();

    }
}