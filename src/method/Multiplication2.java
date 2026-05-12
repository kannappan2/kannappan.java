package method;

public class Multiplication2 {
   public void manivel(int num) {
      for (int k = 1; k<=12; k++)
         System.out.println("multiplication:" + num + "*" + k + "=" + (num*k));
   }

   public static void main(String[] args) {
      Multiplication2 yutham = new Multiplication2();
      yutham.manivel(2);
   }

}
