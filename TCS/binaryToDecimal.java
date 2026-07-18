import java.util.Scanner;

public class binaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int decNo = 0;
        int power = 1;
        while (n != 0) {
            int digit = n % 10;
            n = n / 10;
            decNo = decNo + digit * power;
            power = power * 10;
        }
        System.out.println(decNo);
    }
}
