package entry;

import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ender the table ");
        int k= sc.nextInt();


        for (int s=1;s<=10;s++) {
            System.out.println(k + " *  " + s + " = " + (k*s));
        }

    }
}
