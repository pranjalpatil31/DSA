import java.util.Scanner;
import java.lang.Math;
public class armStrongNumber {
    public static int power(int base, int exp) {
        int power = 1;
        for(int i = 1; i <= exp; i++) {
            power = power * base;
        }
        return power;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int digit = 0;
        int temp = n;
        while(temp != 0) {
            temp = temp/10;
            digit++;
        }

        int original = n;
        int sum = 0;
        while (n != 0) {
            int rem = n%10;
            sum = sum + power(rem, digit);
            // sum = sum + (int)Math.pow(rem, digit);
            n = n/10;
        }
        if(original == sum) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}