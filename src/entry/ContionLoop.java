package entry;

import com.sun.source.tree.WhileLoopTree;

import java.util.Scanner;
public class ContionLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value 1");
        int num1 = sc.nextInt();
        System.out.println("Enter value 2");
        int num2 = sc.nextInt();
        int num3 = num1 + num2;
        System.out.println("result is " + num3);
        for (int i=num1; i<=num2;i++){

            System.out.println(i);
        }
sc.close();
    }
}