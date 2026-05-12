package entry;

import java.awt.*;
import java.util.Scanner;

public class doloop14 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Ender value 1:");
        int x=sc.nextInt();
        System.out.println("Ender value 2");
        int y=sc.nextInt();
        do{
            System.out.println(x);
            x++;
        }
        while (x<=y);



    }
}
