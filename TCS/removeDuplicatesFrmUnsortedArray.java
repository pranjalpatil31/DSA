import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class removeDuplicatesFrmUnsortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Arrays.sort(arr);

        // int i = 1;
        // for(int j =1; j < arr.length; j++) {
        //     if(arr[j] != arr[j-1]) {
        //         arr[i] = arr[j];
        //         i++;
        //     }
        // }
        // for(int k = 0; k < i; k++) {
        //     System.out.print(arr[k] + " ");
        // }

        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        for(int num : arr) {
            lhs.add(num);
        }
        for(int num : lhs) {
            System.out.print(num + " ");
        }
    }
}
