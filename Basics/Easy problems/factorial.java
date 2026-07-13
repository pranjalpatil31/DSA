import java.util.Scanner;
import java.math.*;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        //long int for(n<=20)
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println(fact);

        //biginteger method for (1<=n<=1000)
        BigInteger bigfact = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            bigfact = bigfact.multiply(BigInteger.valueOf(i));
        }
        System.out.println(bigfact);
    }
}
