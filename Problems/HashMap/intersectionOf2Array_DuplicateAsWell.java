import java.util.HashMap;
import java.util.Scanner;

public class intersectionOf2Array_DuplicateAsWell {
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

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int n : arr1) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for(int n : arr2) {
            if(map.containsKey(n) && map.get(n) > 0) {
                System.out.print(n);
                map.put(n, map.get(n) - 1);
            }
        }
    }
}
