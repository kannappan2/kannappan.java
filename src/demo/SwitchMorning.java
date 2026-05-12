package demo;

public class SwitchMorning {
    public static void main(String[] args) {
        String days = ("frida");
        switch (days) {
            case "monday":
                System.out.println("monday");
                break;
            case "tuesday":
                System.out.println("tuesday");
                break;
            case "wenesday":
                System.out.println("wenesday");
                break;
            case "thirusday":
                System.out.println("thirusday");
                break;
            case"friday":
                System.out.println("friay");
                break;
            case "saturday":
                System.out.println("saturday");
                break;
            case   "frid":
                System.out.println("sanday");
                break;
            default:
                System.out.println("pongal");
        }
    }
}