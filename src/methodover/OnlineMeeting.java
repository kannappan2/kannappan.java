package methodover;


 public class OnlineMeeting {
  void online(String title){
   System.out.println("Team meeting"+title);

  }void online(String title,double time){
   System.out.println("Team meeting:"+title);
   System.out.println(" Meeting Time:"+time);
  }void online(String title,double time ,String platform){
   System.out.println(" Team meeting:"+title);
   System.out.println(" Meeting Time:"+time);
   System.out.println("Platform:"+platform);
  }

  public static void main(String[] args) {
   OnlineMeeting obj=new OnlineMeeting();
   obj.online("Discussion");
   obj.online(" project review",10);
   obj.online("Clint meeting ",2.00,"zoom");
  }
}