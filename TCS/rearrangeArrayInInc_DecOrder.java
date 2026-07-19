import java.util.Arrays;
import java.util.Scanner;

public class rearrangeArrayInInc_DecOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        int[] newArr = new int[n];
        int k = 0;

        for(int i = 0; i < (n+1)/2; i++) {
            newArr[k] = arr[i];
            k++;
        }

        for(int i = n-1; i >= (n+1)/2; i--) {
            newArr[k] = arr[i];
            k++;
        }

        for(int num : newArr) {
            System.out.print(num + " ");
        }

        

    }
}
