import java.util.*;
public class ValidAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        if(s1.length() != s2.length()) {
            System.out.println("Not a Anagram");
            return;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            if(map.containsKey(ch) == false) {
                System.out.println("Not a Anagram");
                return;
            } else if(map.get(ch) == 1) {
                map.remove(ch);
            } else {
                map.put(ch, map.get(ch) - 1);
            }
        }
        if(map.size() == 0) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not a Anagram");
        }
    }
}
