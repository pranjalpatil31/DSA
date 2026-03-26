import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class InfixConversion {
    // RULES
    // ( -----> push in opeator
    // operand ---> push in prefix and postfix stack
    // ) ----> pop till (, pop 1 operator and 2 pre and post fix operand
    // operator = pop operator with >= priority till (, stack become empty, low
    // priority
    // |    |
    // | v2 |
    // | v1 |
    // |____|
    // PREFIX = OPERATOR Value 1 Value 2
    // POSTFIX = Value1 Value 2 OPERATOR

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String exp = br.readLine();

        Stack<String> postfix = new Stack<>();
        Stack<String> prefix = new Stack<>();
        Stack<Character> operator = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (ch == '(') {
                operator.push(ch);
            } else if ((ch >= '0' && ch <= '9') || (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                postfix.push(ch + "");
                prefix.push(ch + "");
            } else if (ch == ')') {
                while (operator.peek() != '(') {
                    char oprtr = operator.pop();

                    String postV2 = postfix.pop();
                    String postV1 = postfix.pop();
                    String postV = postV1 + postV2 + oprtr;
                    postfix.push(postV);

                    String preV2 = prefix.pop();
                    String preV1 = prefix.pop();
                    String preV = oprtr + preV1 + preV2;
                    prefix.push(preV);
                }
                operator.pop();
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                while (operator.size() > 0 && operator.peek() != '(' && precedence(ch) <= precedence(operator.peek())) {
                    char oprtr = operator.pop();

                    String postV2 = postfix.pop();
                    String postV1 = postfix.pop();
                    String postV = postV1 + postV2 + oprtr;
                    postfix.push(postV);

                    String preV2 = prefix.pop();
                    String preV1 = prefix.pop();
                    String preV = oprtr + preV1 + preV2;
                    prefix.push(preV);
                }
                operator.push(ch);
            }
        }

        // stack is not empty
        while (operator.size() > 0) {
            char oprtr = operator.pop();

            String postV2 = postfix.pop();
            String postV1 = postfix.pop();
            String postV = postV1 + postV2 + oprtr;
            postfix.push(postV);

            String preV2 = prefix.pop();
            String preV1 = prefix.pop();
            String preV = oprtr + preV1 + preV2;
            prefix.push(preV);
        }

        System.out.println("PostFix Conversion : " + postfix.peek());
        System.out.println("PreFix Conversion : " + prefix.peek());

    }

    public static int precedence(char operator) {
        if (operator == '+' || operator == '-') {
            return 1;
        } else if (operator == '*' || operator == '/') {
            return 2;
        } else {
            return 0;
        }
    }

}
