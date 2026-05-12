package jumpingstatement;

public class MethodOverloading {
    public void add(int a ,int b){
        System.out.println("sum of a+b:" +(a+b));
    }
public void add(int a,int b,int c){
    System.out.println("sum of a+b+c:"+(a+b+c));
}
public void add(int a,int b,double c){
    System.out.println("sum of a+b+c:"+(a+b+c));
}

    public static void main(String[] args) {
        MethodOverloading op=new MethodOverloading();
        op.add(12,22);
        op.add(12,11,21);
        op.add(13,15,11.2);
    }

}
