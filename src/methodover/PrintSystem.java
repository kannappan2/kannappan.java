package methodover;

public class PrintSystem {
    void Print(int a) {
        System.out.println("Print inter value:" + a);
    }
    void Print(float e){
        System.out.println("Print float value:"+e);

    }
    void Print(char a){

        System.out.println("Print char value:"+a);
    }

    public static void main(String[] args) {
        PrintSystem obj=new PrintSystem();
        obj.Print(1233);
        obj.Print(455.4f);
        obj.Print('s');
    }
}
