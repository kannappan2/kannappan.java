package fibonacci;

public class Fibonacci1 {
    public static void main(String[] args) {
        int num=10,a=0,b=1;
        System.out.println("Fibonacci series:");
      //  for  (int i=1;i<=num;i++);
        for (int i = 1;i <= num; i ++)
        {
System.out.println(a+" ");
            int sum=a + b;
            a=b;
            b=sum;
        }
}
}

