import java.util.HashMap;
import java.util.Scanner;

public class symmetricPairInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int[][] arr = new int[rows][2];
        for(int i = 0; i < rows; i++) {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < rows; i++) {
            int a = arr[i][0];
            int b = arr[i][1];
            if(map.containsKey(b) && map.get(b) == a) {
                System.out.println(a + " " + b);
            } else {
                map.put(a, b);
            }
        }
    }
}
