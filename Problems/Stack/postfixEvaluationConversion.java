import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class postfixEvaluationConversion {
    //RULES
        //Value stack, Prefix Stack, Infix Stack 
        //operand ---> push 
        //operator ----> pop 2 elemnet, process it , then push it
        //INFIX = value 1 operator value 2
        //PREFIX = Operator Value1 value 2
        //Postfix = Value 1 value 2 operator 

        public static void main(String[] args) throws Exception {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Enter Postfix Expression : ");
            String exp = br.readLine();

            Stack<Integer> value = new Stack<>();
            Stack<String> infix = new Stack<>();
            Stack<String> prefix = new Stack<>();

            for(int i = 0; i < exp.length(); i++) {
                char ch = exp.charAt(i);
                if(ch == ' ') continue;
                if(ch =='+' || ch == '-' || ch == '*' || ch == '/') {
                    int value2 = value.pop();
                    int value1 = value.pop();
                    int val = operations(value1, value2, ch);
                    value.push(val);

                    String inV2 = infix.pop();
                    String inV1 = infix.pop();
                    String inVal = "(" + inV1 + ch + inV2 + ")";
                    infix.push(inVal);

                    String preV2 = prefix.pop();
                    String preV1 = prefix.pop();
                    String preVal = ch + preV1 + preV2;
                    prefix.push(preVal);
                } else {
                    value.push(ch - '0');
                    infix.push(ch + "");
                    prefix.push(ch + "");
                }
            }

            System.out.println("PostFix Evaluation : " + value.peek());
            System.out.println("Postfix to Infix Expression Conversion : " + infix.peek());
            System.out.println("Postfix to Prefix Expression Conversion : " + prefix.peek());
        }      

        public static int operations(int value1, int value2, char operator) {
            if(operator == '+') {
                return value1 +  value2;
            } else if(operator == '-') {
                return value1 -  value2;
            } else if(operator == '*') {
                return value1 *  value2;
            } else if(operator == '/') {
                return value1 /  value2;
            } else {
                return 0;
            }
        }
}
