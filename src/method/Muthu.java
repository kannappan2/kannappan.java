
package method;

import java.util.Scanner;

public class Muthu {
    public void raja(int x,int y){

        if (x>y) {
            System.out.println(x + "is  greater than" + y);
        }
else{
            System.out.println(" y is greater");
        }
}

public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("enter x value;");
    int x=sc.nextInt();
    System.out.println("enter y value;");
    int y=sc.nextInt();

    Muthu pq=new Muthu();

    pq.raja(x,y);
}
}