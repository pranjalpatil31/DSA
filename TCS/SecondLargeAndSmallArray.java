import java.util.Scanner;

public class SecondLargeAndSmallArray {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            if(arr[i] > max1) {
                max1 = arr[i];
            }
            if(arr[i] < min1) {
                min1 = arr[i];
            }
        }
        for(int i = 0; i < n; i++) {
            if(arr[i] > max2 && arr[i]!=max1) {
                max2 = arr[i];
            }
            if(arr[i] < min2 && arr[i]!=min1) {
                min2 = arr[i];
            }
        }
        System.out.println(max2 + " " + min2);
    }
}
