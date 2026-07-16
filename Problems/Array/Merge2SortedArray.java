import java.util.*;
public class Merge2SortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Array 1");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];

        for(int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Array 2");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];

        for(int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
        int[] merge = new int[n1+n2];
        int i = 0, j = 0, k = 0;
        while(i < arr1.length && j < arr2.length) {
            if(arr1[i] < arr2[j]) {
                merge[k] = arr1[i];
                i++;
                k++;
            } else {
                merge[k] = arr2[j];
                j++;
                k++;
            }
        }
        while(i < arr1.length) {
            merge[k] = arr1[i];
                i++;
                k++;
        }

        while(j < arr2.length) {
            merge[k] = arr2[j];
                j++;
                k++;
        }

        for(int ele = 0; ele < merge.length; ele++) {
            System.out.print(merge[ele] + " ");
        }
    }
}
