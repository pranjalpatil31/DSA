import java.util.*;

// A 
// B B 
// C C C 
// D D D D 

public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char ch = 'A';
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print(ch + " ");  
            }
            ch = (char)(ch+1);
            System.out.println();
        }
    }
}
