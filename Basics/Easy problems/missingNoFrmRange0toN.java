import java.util.*;
public class missingNoFrmRange0toN {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }  
        int total = n * (n+1) / 2;
        int sum = 0;
        for(int num : arr) {
            sum += num;
        }
        int missNo = total - sum;
        System.out.println(missNo);

        // int xor = 0;
        // for(int i = 0; i <= n; i++) {
        //     xor ^= i;
        // }
        // for(int num : arr) {
        //     xor ^= num;
        // }
        // System.out.println(xor);
        
    }
}
