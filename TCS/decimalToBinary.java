import java.util.Scanner;

public class decimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        int power = 1;
        while(n != 0) {
            int digit = n%2;
            n = n / 2;
            rev = rev + digit * power;
            power = power * 10;
        }
        System.out.println(rev);
    }
}
