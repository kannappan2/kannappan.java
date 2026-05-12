package constructor;

public class arr {
    public static void main(String[] args) {

        int reverse[] = {22, 3, 45, 34, 11, 18, 12, 21, 44, 33, 66, 77, 88};
        int evencount = 0;
        int oddcount = 0;
        for (int x = 0; x < reverse.length; x++) {
          //  evencount += reverse[x];

            if (reverse[x] % 2 == 0) {
                evencount++;

            } else {
                oddcount++;
            }
        }
        System.out.println(" even count=" + evencount);
        System.out.println("add count =" + oddcount);

        int[] even = new int[evencount];
        int[] odd = new int[oddcount];

        int e = 0, o = 0;
        for (int x = 0; x < reverse.length; x++) {
            if (reverse[x] % 2 == 0) {
                even[e++] = reverse[x];

            } else {
                odd[o++] = reverse[x];
            }
            }
            System.out.println("even numbers");
            for (int i = 0; i < even.length; i++) {
                System.out.println(even[i]);
            }
            System.out.println("odd number");
            for (int i = 0; i < odd.length; i++) {
                System.out.println(odd[i]);

            }


        }

}













