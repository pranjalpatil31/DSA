import java.util.*;
import java.lang.*;

public class Largestof3Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        // int large = Math.max(a, Math.max(a, Math.max(b, c)));
        int large = a;
        if(b > large) {
            large = b;
        }
        if(c > large) {
            large = c;
        }
        System.out.println(large);
    }
}
