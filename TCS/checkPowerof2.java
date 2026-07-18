import java.util.Scanner;

public class checkPowerof2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // if(n <= 0) {
        //     System.out.println("No");
        //     return;
        // }
        // while(n > 1) {
        //     if(n%2 != 0) {
        //         System.out.println("No");
        //         return;
        //     }
        //     n = n / 2;
        // }
        // System.out.println("Yes");


        //Bit Manipulation
        int val = n & (n-1);
        if(val == 0) {
            System.out.println("Yes");
        } else {
            System.out.println("False");
        }
    }
}
