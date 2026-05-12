package methodover;

public class MarkStudent {
    void DisplayMarks(int english, int maths ,int science) {
        System.out.println("English Mark :" + english);
        System.out.println("maths Mark   :" + maths);
        System.out.println("Science Mark :" + science);
    }


    public static void main(String[] args) {
MarkStudent obj=new MarkStudent();
obj.DisplayMarks(89,77,66);


    }

}