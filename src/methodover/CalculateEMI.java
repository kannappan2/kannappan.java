package methodover;

public class CalculateEMI {
    void EMI(int bike) {
        System.out.println("Bike Loan :" + bike);
    }
    void EMI(int bike ,int car){
        System.out.println("Bike Loan :" + bike);
        System.out.println("Car Loan:"+car);
    }void EMI(int bike,int car,int house){
        System.out.println("Bike Loan :" + bike);
        System.out.println("Car Loan:"+car);

        System.out.println("House Loan:"+house);
    }

    public static void main(String[] args) {
        CalculateEMI obj=new CalculateEMI()
    ;    obj.EMI(4500);
         obj.EMI(4500,5500);
         obj.EMI(4500,5500,6700);


    }
}
