import java.util.*;
public class bubbleSort {
    public static void bubbleSort(int[] arr) {
        boolean swapped = false;
        for(int iteration = 0; iteration < arr.length - 1; iteration++) {
            for(int j = 0; j < arr.length - iteration - 1; j++) {
                if(arr[j] > arr[j+1]) {
                    swap(arr, j, j+1);
                    swapped = true;
                }
                if(!swapped) {
                    break;
                }
            }
        }
    }
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        bubbleSort(arr);
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}
