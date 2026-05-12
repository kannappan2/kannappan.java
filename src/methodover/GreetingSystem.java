package methodover;

public class GreetingSystem {
    void greet(){
        System.out.println("Good morning");

    }
    void greet(String name){
        System.out.println("Name:"+name);

    }
    void greet (String name, String time){
        System.out.println("Name :"+name+" ,"+"good"+time);
    }

    public static void main(String[] args) {
        GreetingSystem obj=new GreetingSystem();
        obj.greet();
        obj.greet("selvam");
        obj.greet("selvam" ," morning");
    }
}
