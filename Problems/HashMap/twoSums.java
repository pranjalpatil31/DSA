import java.util.HashMap;
import java.util.Scanner;

public class twoSums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Target : ");
        int target = sc.nextInt();

        // for(int i = 0; i < arr.length; i++) {
        //     for(int j = i+1; j < arr.length; j++) {
        //         if(arr[i] + arr[j] == target) {
        //            System.out.println(i + " " + j);
        //         }
        //     }
        // }

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            int complement = target - arr[i];
            if(map.containsKey(complement)) {
                System.out.println(i + " " + map.get(complement));
            }
            map.put(arr[i], i);
        }
    }
}
