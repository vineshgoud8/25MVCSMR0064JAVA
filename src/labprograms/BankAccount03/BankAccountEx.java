package labprograms.BankAccount03;

class BankAccount{
    private double balance;


    //setter method
    public void setBalance(double balance) {
        if (balance>=0){
            this.balance=balance;
        }else{
            System.out.println("Negative Balance is not allowed");
        }
    }
    //Getter method

    public double getBalance() {
        return balance;
    }
}

public class BankAccountEx {
    public static void main(String[] args){
        BankAccount obj=new BankAccount();

        //setting valid balance
        obj.setBalance(100000);
        System.out.println("Balance:"+obj.getBalance());

        //Giving the negative values
        obj.setBalance(-5000);

        //balance should be remain unchanges
        System.out.println("Balance:"+obj.getBalance());

        //Direct access is not allowed
        //obj.balance=10000   //compliation Error
    }
}
