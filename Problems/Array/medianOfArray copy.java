import java.util.Arrays;
import java.util.Scanner;

public class medianOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        double median;
        if(n%2 == 0) {
            median = (arr[n/2] + arr[(n/2) - 1])/2.0;
        } else {
            median = arr[n/2];
        }
        System.out.println(median);
    }
}
