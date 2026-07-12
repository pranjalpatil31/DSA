import java.util.Scanner;
import java.util.HashMap;

public class LongestConsecutiveSequence {  
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc. nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        HashMap<Integer, Boolean> map = new HashMap<>();
        for(int val: arr) {
            map.put(val, true);
        }

        for(int val: arr) {
            if(map.containsKey(val-1)) {
                map.put(val, false);
            }
        }
        int maxStartPnt = 0;
        int maxLen = 0;
        for(int val: map.keySet()) {
            if(map.get(val) == true) {
                int tempLen = 1;
                int tempStartPnt = val;
                while(map.containsKey(tempStartPnt + tempLen)) {
                    tempLen++;
                }
                if(tempLen > maxLen) {
                    maxStartPnt = tempStartPnt;
                    maxLen = tempLen;
                }
            }
        }
        System.out.println("Longest consecutive sequence length: " + maxLen);
        System.out.println("Longest consecutive sequence: ");

        for(int i = 0; i < maxLen ; i++) {
            System.out.print(maxStartPnt+i);
        }

    }
}