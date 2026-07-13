import java.util.*;
public class reverseWordsinString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] words = str.trim().split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i = words.length - 1; i >= 0; i--) {
            if(words[i].length() > 0) {
                sb.append(words[i]);
                sb.append(" ");
            }
        }
        String ans = sb.substring(0, sb.length() - 1).toString();
        System.out.println(ans);
    }
}
