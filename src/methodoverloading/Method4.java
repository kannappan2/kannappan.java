package methodoverloading;

public class Method4 {
    int a = 10;
    int b = 16;
    int c = a + b;


    public static void main(String[] args) {
        {
            Method4 obj=new Method4();
            System.out.println(obj.c);
        }
    }
}