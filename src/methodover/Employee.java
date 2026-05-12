package methodover;

public class Employee {
    void show(int id) {
        System.out.println("Employee id " + id);

    }

    void show(String name) {
        System.out.println("Employee name"+name);
    }

    public static void main(String[] args) {
        Employee obj =new Employee();
        obj.show(2345);
        obj.show("muthu");
    }

}




















