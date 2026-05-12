package method;

//ublic class Maltiplication {

public class Maltiplication {

 public  void Boss(int num ){
     for(int i=1;i<=10;i++)
        System.out.println("multiplication ="+ num + "*" + i +   "=" +(num*i));
    }

    public static void main(String[] args) {
        System.out.println();
        Maltiplication ss=new Maltiplication();
        ss.Boss(8);
       // System.out.println();
    }


}



