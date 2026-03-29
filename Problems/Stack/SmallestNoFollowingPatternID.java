import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class SmallestNoFollowingPatternID {
    // I- Increase , D - Decrease
    // idid pattern string
    // output should be between 1 to 9 with no repeatation
    // d d i d d i d d
    // 3 2 1 6 5 4 9 8 7 // i - 1 2 / d - 2 1
    // take stack and add no = 1 in stack and increment
    // when we get i then pop all the element from stack and print, add the current
    // no in stack

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the pattern string (only 'i' and 'd') : ");
        String pattern = br.readLine();
        Stack<Integer> st = new Stack<>();
        int num = 1;
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            if (ch == 'd') {
                st.push(num);
                num++;
            } else if (ch == 'i') {
                st.push(num);
                num++;
                while (st.size() > 0) {
                    System.out.print(st.pop());
                }
            }
        }
        st.push(num);
        while (st.size() > 0) {
            System.out.print(st.pop());
        }
    }
}
