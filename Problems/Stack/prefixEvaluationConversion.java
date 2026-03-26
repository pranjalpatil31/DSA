import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class prefixEvaluationConversion {
    //RULES
        //Value stack, Postfix Stack, Infix Stack 
        //operand ---> push 
        //operator ----> pop 2 elemnet, process it , then push it
        //INFIX = value 1 operator value 2
        //PREFIX = Operator Value1 value 2
        //Postfix = Value 1 value 2 operator 

        //Start from last of exp i.e RIGHT to LEFT 
        // |    |
        // | v1 |
        // | v2 |
        // |____|
        
        public static void main(String[] args) throws Exception{
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Enter Prefix Expression : ");
            String exp = br.readLine();

            Stack<Integer> value = new Stack<>();
            Stack<String> infix = new Stack<>();
            Stack<String> postfix = new Stack<>();

            for(int i = exp.length() -1 ; i >= 0; i--) {
                char ch = exp.charAt(i);
                if(ch == ' ') continue;
                if(ch =='+' || ch == '-' || ch == '*' || ch == '/') {
                    int value1 = value.pop();
                    int value2 = value.pop();
                    int val = operations(value1, value2, ch);
                    value.push(val);

                    String inV1 = infix.pop();
                    String inV2 = infix.pop();
                    String inVal = "(" + inV1 + ch + inV2 + ")";
                    infix.push(inVal);

                    String postV1 = postfix.pop();
                    String postV2 = postfix.pop();
                    String postVal = postV1 + postV2 + ch;
                    postfix.push(postVal);

                } else {
                    value.push(ch - '0');
                    infix.push(ch + "");
                    postfix.push(ch + "");
                }
            }

            System.out.println("PreFix Evaluation : " + value.peek());
            System.out.println("Pretfix to Infix Expression Conversion : " + infix.peek());
            System.out.println("Prefix to Postfix Expression Conversion : " + postfix.peek());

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
