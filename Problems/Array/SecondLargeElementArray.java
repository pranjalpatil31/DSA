import java.util.*;
public class SecondLargeElementArray{
    public static int secondDistinctLarge(int n, int arr[]) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max1) {
                max1 = arr[i];
            }
        }
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max2 && arr[i] != max1) {
                max2 = arr[i];
            }
        }
        return max2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("2nd Large Element in array : " + secondDistinctLarge(n, arr));
    }
}