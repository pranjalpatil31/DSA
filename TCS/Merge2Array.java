import java.util.*;
public class Merge2Array {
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
        for(int i = 0; i < arr1.length; i++) {
            merge[i] = arr1[i];
        }
        for(int i = 0; i < arr2.length; i++) {
            merge[n1+i] = arr2[i];
        }
        for(int num : merge) {
            System.out.print(num + " ");
        }

    }
}
