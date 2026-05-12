package constructor;

public class Salries {
    public static void main(String[] args) {
        int[] salaries = {44000, 76000, 87000, 65000, 98000, 94000};
        int highest = salaries[0];
        int sechighest = salaries[0];
        for (int salarie : salaries) {
            if (salarie > highest) {
                highest = salarie;
            }


            System.out.println("Highest salaries " + highest);
        }
    }
}
