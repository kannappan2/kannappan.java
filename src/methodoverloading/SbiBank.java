package methodoverloading;

public class SbiBank extends BankSystem {
    @Override
    void InterestRate(){
        System.out.println("SBI Bank interest rate 6.5");
    }
}
