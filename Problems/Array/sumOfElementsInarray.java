import java.util.*;
public class sumOfElementsInarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array 1 :");
        int n1 = sc.nextInt();
        int arr[] = new int[n1];
        System.out.println("Enter elements of Array 1");
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int val : arr) {
            sum += val;
        }
        System.out.println("Sum "  + sum);
    }
}
