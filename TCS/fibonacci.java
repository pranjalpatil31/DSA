import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
        // Print first N terms
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0, b = 1;
        for(int i = 1; i <=  n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b; 
            b = c;
        }

        // Find the Nth Fibonacci number 
        // if (n <= 1) return n;

        // int a = 0, b = 1;

        // for (int i = 2; i <= n; i++) {
        //     int c = a + b;
        //     a = b;
        //     b = c;
        // }

        // return b;
    }
}
