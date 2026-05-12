package methodoverloading;

public class BankSystemDeno {
    public static void main(String[] args){

        SbiBank obj=new SbiBank();
     // BankSystem obj= new BankSystem();
      obj.InterestRate();
      ICICBank obi =new ICICBank();
      obi.InterestRate();
      HDFCBank obk=new HDFCBank();

      obk.InterestRate();
    }
}
