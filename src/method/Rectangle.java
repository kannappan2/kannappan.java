package method;

public class Rectangle {
    public void raja (float length,float bredth)

    {
        float area=length*bredth;
System.out.println("Rectangle="+area);

    }

    public static void main(String[] args) {
        Rectangle oi=new Rectangle();
       oi.raja(3,6);
}
}