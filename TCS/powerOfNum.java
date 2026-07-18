import java.util.Scanner;

public class powerOfNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pow = sc.nextInt();
        int ans = 1;
        for(int i = 0; i < pow; i++) {
            ans = ans * n;
        }
        System.out.println(ans);
    }
}
