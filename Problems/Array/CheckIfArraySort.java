import java.util.*;
public class CheckIfArraySort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        boolean isSort = true;
        for(int i = 0; i < arr.length - 1; i++) {
            if(arr[i] > arr[i+1]) {
                isSort = false;
                break;
            }
        }
        if(isSort) {
            System.out.println("Sorted Array");
        } else {
            System.out.println("Unsorted array");
        }

    }
}