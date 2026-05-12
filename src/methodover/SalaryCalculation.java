package methodover;

public class SalaryCalculation {
        void CalculateSalary(double a) {
            System.out.println("Salary:" + a);
        }
        void CalculateSalary(double q,int b){
            System.out.println("Salary:"+q+" ,"+"bonus"+b);

        }
        void CalculateSalary(double a, int s,int e){
            System.out.println("Salary:"+s+"Bonus:"+"overtime"+e);

        }

    public static void main(String[] args) {
        SalaryCalculation obj=new SalaryCalculation();
        obj.CalculateSalary(67789.5);
        obj.CalculateSalary(5667.3,896);
        obj.CalculateSalary(23455.8,456,12);
    }
}
