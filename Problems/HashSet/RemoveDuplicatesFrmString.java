import java.util.*;
public class RemoveDuplicatesFrmString {

    public static String removeDupliChar(String str) {
        // String newStr = "";
        // for(int i = 0; i < str.length(); i++) {
        //     char ch = str.charAt(i);
        //     if(newStr.indexOf(ch) == -1) {
        //         newStr += ch;
        //     }
        // }
        // return newStr;

        HashSet<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(!set.contains(ch)) {
                set.add(ch);
                sb.append(ch);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println("New String is : " + removeDupliChar(str));
    }
}
