package methodover;

public class HotelBook {
    void Room(int rent){
        System.out.println("Single Room:"+rent);
    }
    void Room(double rent2){
        System.out.println("double Room:"+rent2);

    }
    void Room(int rent,int rent2,int  rent3){
       // System.out.println("Single Room:"+rent);
       // System.out.println("Double Room:"+rent);
        System.out.println("AcRoom:"+rent3);
    }

    public static void main(String[] args) {
        HotelBook obj=new HotelBook();
        obj.Room(5000);
        obj.Room(8000.0);
        obj.Room(5000,8000,12000);
    }




















}
