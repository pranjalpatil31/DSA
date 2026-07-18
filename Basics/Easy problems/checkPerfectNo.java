import java.util.Scanner;

public class checkPerfectNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // int sum = 0;
        // for(int i = 1; i < n; i++) {
        //     if(n%i == 0) {
        //         sum += i;
        //     }
        // }

        if(n <= 1) {
            System.out.println("Not Perfect");
            return;
        }
        int sum = 1;
        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) {
                    sum += i;
                    if(i != n / i)
                        sum += n / i;
            }
        }
        if(sum == n) {
            System.out.println("Perfect No");
        } else {
            System.out.println("Not Perfect");
        }
    }
}
