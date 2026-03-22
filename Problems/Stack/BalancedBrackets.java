import java.util.Scanner;
import java.util.Stack;

public class BalancedBrackets {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Expression : ");
        String exp = sc.nextLine();

        Stack<Character> st = new Stack<>();
        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else if (ch == ')') {
                boolean result = handleClosing(st, '(');
                if (result == false) {
                    System.out.println(result);
                    return;
                }
            } else if (ch == '}') {
                boolean result = handleClosing(st, '{');
                if (result == false) {
                    System.out.println(result);
                    return;
                }
            } else if (ch == ']') {
                boolean result = handleClosing(st, '[');
                if (result == false) {
                    System.out.println(result);
                    return;
                }
            } else {

            }

        }

        if (st.size() == 0) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

    }

    public static boolean handleClosing(Stack<Character> st, char correspondingOpeningChar) {
        if (st.size() == 0) {
            return false;
        } else if (st.peek() != correspondingOpeningChar) {
            return false;
        } else {
            st.pop();
            return true;
        }
    }
}
