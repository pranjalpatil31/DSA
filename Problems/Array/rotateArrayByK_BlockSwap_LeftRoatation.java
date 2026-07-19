import java.util.Scanner;

public class rotateArrayByK_BlockSwap_LeftRoatation {
    public static void swap(int[] arr, int i, int j, int k) {
        for(int x = 0; x < k; x++) {
            int temp = arr[i + x];
            arr[i + x] = arr[j + x];
            arr[j + x] = temp;
        }
    }
    public static void leftrotate(int[] arr, int k) {
        if(k == 0 || k == arr.length) {
            return;
        }
        int i = k;
        int j = arr.length - k;
        while(i != j) {
            if(i < j) {
                swap(arr, k - i, k + j - i, i);
                j = j - i;

            } else {
                swap(arr, k - i, k, j);
                i = i - j;
            }
        }
        swap(arr, k - i, k, i);
        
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
        leftrotate(arr, k);
        for(int val : arr) {
            System.out.print(val + " ");
        }
    }
}
