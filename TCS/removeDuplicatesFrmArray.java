import java.util.ArrayList;
import java.util.Scanner;

public class removeDuplicatesFrmArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int i = 1;
        for(int j =1; j < arr.length; j++) {
            if(arr[j] != arr[j-1]) {
                arr[i] = arr[j];
                i++;
            }
        }
        for(int k = 0; k < i; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}