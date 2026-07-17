import java.util.*;
public class rotateArrayByK {

    public static void reverse(int[] arr, int i, int j) {
        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public static void rotate(int[] arr, int k) {
        k = k % arr.length;

        if(k < 0) {
            k = k + arr.length;
        }
        
        reverse(arr, 0, arr.length - k -1);
        reverse(arr, arr.length - k, arr.length - 1);
        reverse(arr, 0, arr.length - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter k position : ");
        int k = sc.nextInt();
        rotate(arr, k);
        for(int val : arr) {
            System.out.print(val + " ");
        }
    }
}
