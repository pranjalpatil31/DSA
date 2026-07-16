import java.util.*;

public class findduplicateAndMissNofrom0toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<arr.length;i++)
        {
            arr[i] = sc.nextInt();
        }

        int xor = 0;
        for(int i = 0; i < arr.length; i++) {
            xor ^= arr[i];
        }
        for(int i = 1; i <= arr.length; i++) {
            xor ^= i;
        }
        int rightmostSetBit = xor & -xor;
        int x = 0, y = 0;
        for(int val : arr) {
            if((val & rightmostSetBit) == 0) {
                x = x ^ val;
            } else {
                y = y ^ val;
            }
        }
        for(int i = 1; i <= n; i++) {
            if((i & rightmostSetBit) == 0) {
                x = x ^ i;
            } else {
                y = y ^ i;
            }
        }
        for(int val : arr) {
            if(val == x) {
                System.out.println("Missing Number : " + y);
                System.out.println("Repeating Number : " + x);
                break;
            } else if(val == y) {
                System.out.println("Missing Number : " + x);
                System.out.println("Repeating Number : " + y);
                break;
            }
        }
    }
}
