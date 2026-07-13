import java.util.Scanner;
public class ReverseInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean neg = false;
        if(n < 0) {
            neg = true;
            n = -n;
        }
        long rev = 0;
        while(n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        if(neg) {
            rev = -rev;
        }
        if(rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) {
            System.out.println(0);
        } else {
            System.out.println((int)rev);
        }
    }
}
