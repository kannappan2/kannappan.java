package methodove;
 public class AreaCalculation{
 void area(int a){

        System.out.println(" square"+(a*a));
    }
    void area(int length,int height){
        System.out.println("rectangle"+(length*height));
    }
    void  area(double r){
        System.out.println("circle  ="+(3.14*r*r));
    }

    public static void main(String[] args) {
        AreaCalculation obj = new AreaCalculation();
        obj.area(4);
        obj.area(12, 16);
        obj.area(5.0);
    }
}


