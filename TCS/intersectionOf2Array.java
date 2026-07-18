import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class intersectionOf2Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array 1 :");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];
        System.out.println("Enter elements of Array 1");
        for(int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter length of Array 2 :");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];
        System.out.println("Enter elements of Array 2");
        for(int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }

        // for(int i = 0; i < n1; i++) {
        //     for(int j = 0; j < n2; j++) {
        //         if(arr1[i] == arr2[j]) {
        //             System.out.print(arr1[i] + " ");
        //             break;
        //         }
        //     }
        // }

        HashSet<Integer> set = new HashSet<>();
        for(int n : arr1) {
            set.add(n);
        }
        ArrayList<Integer> result = new ArrayList<>();
        for(int n : arr2) {
            if(set.contains(n)) {
                result.add(n);
                set.remove(n);
            }
        }
        int[] ans = new int[result.size()];
        for(int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
            System.out.print(ans[i]);
        }
    }
}
