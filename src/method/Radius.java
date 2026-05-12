package method;

public class Radius {
    public void areacircle(double radius){
        double area=(3.14*radius*radius);
        System.out.println("area of circle="+area);

    }

    public static void main(String[] args) {
        Radius pkm=new Radius();
        pkm.areacircle(4);
    }
}
