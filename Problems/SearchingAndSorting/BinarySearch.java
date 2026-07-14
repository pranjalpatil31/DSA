import java.util.*;
public class BinarySearch {
    public static int binarySearch(int target, int arr[]) {
        int low = 0;
        int high = arr.length - 1;
        while(low <= high) {
            int mid = (low + high) / 2;
            if(arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target element to search: ");
        int target = sc.nextInt();
        int index = binarySearch(target, arr);
        if(index == -1) {
            System.out.println("Unsuccessful search");
        } else {
            System.out.println("Element found at index " + index);
        }
    }
}
