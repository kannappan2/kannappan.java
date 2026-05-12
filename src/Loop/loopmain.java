package Loop;

import java.util.Scanner;

public class loopmain {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  value:");
        int s= sc.nextInt();
        System.out.println("Enter 2 value");
        int r= sc.nextInt();
        do {
            System.out.println(s);
            s++;
        }
        while (s<=r);
    }

}
