import java.util.HashMap;
import java.util.Scanner;

public class countFrquencyOfEachElement {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int key : map.keySet()) {
            System.out.println(key + " --- " + map.get(key));
        }
        for(int val : map.values()) {
            System.out.println(val);
        }
    }
}
