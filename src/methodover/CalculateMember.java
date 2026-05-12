package methodover;

public class CalculateMember {
    void Gym(int fees) {
        System.out.println("Silver Membership" + fees);
    }
void Gym(int fees ,String type){
    System.out.println("Gold Membership:"+fees);
    System.out.println("Type :"+type);
}void Gym(int fees ,String type,String months){
        System.out.println("Diamond:"+fees);
        System.out.println("Type:"+type);
        System.out.println(" Duration of Months:"+months);


    }

    public static void main(String[] args) {
        CalculateMember obj=new CalculateMember();
        obj.Gym(8000);
        obj.Gym(8500,"gold");
        obj.Gym(9000,"diamond","3 months");
    }
}