package fibonacci;

public class Fibonacc2 {
    public static void main(String[] args) {
        int rk=12 ,e=0, s=1;
        System.out.println("Fibonacci series ");
        for (int i=0;i<=12;i++){
            System.out.println(s+ " ");
            int o=e+s;
            e=s;
            s=o;
        }
    }
}
