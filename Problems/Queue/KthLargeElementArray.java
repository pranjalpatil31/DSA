import java.io.*;
import java.util.*;

public class KthLargeElementArray {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        int k = Integer.parseInt(br.readLine());
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < arr.length; i++) {
            if(i < k) {
                pq.add(arr[i]);
            } else {
                if(arr[i] > pq.peek()) {
                    pq.remove();
                    pq.add(arr[i]);
                }
            }
        }
        System.out.println("Printing K largest elements of array : " + pq.peek());
        while(pq.size() > 0) {
            System.out.print(pq.remove() + "\t");
        }
    }
}
