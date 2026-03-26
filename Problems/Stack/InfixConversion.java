import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class InfixConversion {
    // RULES
        // ( -----> push in opeator
        //operand ---> push in prefix and postfix stack
        // ) ----> pop till (, pop 1 operator and 2 pre and post fix operand
        // operator = pop operator with >= priority till (, stack become empty, low priority
        // |    |
        // | v2 |
        // | v1 |
        // |____|
        // PREFIX = OPERATOR Value 1 Value 2
        //POSTFIX = Value1 Value 2 OPERATOR

        public static void main(String[] args) throws Exception {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String exp = br.readLine();

            Stack<String> postfix = new Stack<>();
            Stack<String> prefix = new Stack<>();
            Stack<Character> operator = new Stack<>();

            for(int i = 0; i < exp.length(); i++) {
                char ch = exp.charAt(i);

                if(ch == '(') {

                } else if((ch >= '0' &&  ch <= '9') || (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <='Z')) {

                } else if(ch == ')') {

                } else if(ch == '+' || ch == '-' || ch == '*' || ch == '/') {

                }
            }
        }

        public static int precedence(char operator) {
            if(operator =='+' || operator =='-') {

            } else if(operator =='*' || operator =='/') {

            } 
        }
}
