import java.util.*;
public class findDuplicateElementInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Arrays.sort(arr);
        // for(int i = 0; i < arr.length - 1; i++) {
        //     if(arr[i] == arr[i+1]) {
        //         System.out.println(arr[i]);
        //     }
        // }

        // HashSet<Integer> set = new HashSet<>();
        // for(int num : arr) {
        //     if(set.contains(num)) {
        //         System.out.println(num);
        //     }  
        //     set.add(num);      
        // }

        int slow = arr[0];
        int fast = arr[0];
        do {
            slow = arr[slow];
            fast = arr[arr[fast]];
        } while(slow != fast);
        slow = arr[0];
        while(slow != fast) {
            slow = arr[slow];
            fast = arr[fast];
        }
        System.out.println(slow + " " + fast);
    }
}
