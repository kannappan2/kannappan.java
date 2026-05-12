package methodover;

public class Calculate {
    void add(int a, int b) {
        System.out.println("sum of value="+(a+b));
    }

    void add(int a, int b, int c) {
        System.out.println("sum of value="+(a+b+c));

    }

    void add(int a, int b, int c, double d) {
        System.out.println("sum of decimal value ="+(a+b+c+d));
    }

    public static void main(String[] args) {
        Calculate obj = new Calculate();
        obj.add(12, 21);
        obj.add(126, 6, 12);
        obj.add(12, 32, 45, 12.9);
    }
}