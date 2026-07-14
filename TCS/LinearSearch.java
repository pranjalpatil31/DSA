import java.util.*;
public class LinearSearch {
    public static int linearSearch(int n, int target, int arr[]){
        if(arr.length == 0) {
            return -1;
        }
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                return i;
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
        int index = linearSearch(n, target, arr);
        if(index == -1) {
            System.out.println("Unsuccessful search");
        } else {
            System.out.println("Element found at index " + index);
        }
    }
}
