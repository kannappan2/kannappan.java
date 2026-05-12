package methodover;

public class BankSystem {
    void deposit (double amount ){
        System.out.println("Amount Deposit:");
        System.out.println("Amount deposited:"+amount);
    }
    void deposit(double amount,int ChequeNumber){
        System.out.println("Cheque deposit:");
        System.out.println("Amount deposited:"+amount);
        System.out.println("cheque Number:"+ChequeNumber);

    }
    void deposit(double amount,String Name,String bankname ){
        System.out.println("Online Transfer");
        System.out.println("Amount Deposited:"+amount);
        System.out.println("Account name:"+Name);
        System.out.println("Bank Name :"+bankname);
    }

    public static void main(String[] args) {
        BankSystem obj=new BankSystem();
        obj.deposit(87644.0);
        obj.deposit(8766455.0,987654310);
        obj.deposit(67453,"selvam","Canara Bank");
    }



















}
