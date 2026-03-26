import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class InfixEvaluation {

    // only 1 digit no is processing 

    //RULES 
        // operand , () ---> push
        // ) ----> pop till (, pop (
        //operator =
            // * pop operator with >= priority till (, stack become empty, low priority operator comes in stack
        //priority =
            // */ , ^, +-

        // when opeartor pop , 2 operand pops

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Infix Expression : ");
        String exp = br.readLine();

        Stack<Integer> operand = new Stack<>();
        Stack<Character> operator = new Stack<>();
        for(int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if(ch == '(') {
                operator.push(ch);
            } else if(Character.isDigit(ch)) {
                // 0 ASCII 48 , substract will convert character into integer.
                operand.push(ch - '0'); 
            } else if(ch == ')') {
                while (operator.peek() != '(') {
                    // 1 pop in operator & 2 pop in operands
                    char oprtr = operator.pop();
                    int value2 = operand.pop();     //1st we write value 2 to et a - b or a + b
                    int value1 = operand.pop();

                    int opValue = operations(value1, value2, oprtr);
                    operand.push(opValue);
                }
                operator.pop();
            } else if(ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                //ch is wanting high or equal priority to process first after processing push it 
                while (operator.size() > 0 && operator.peek() != '(' && precedence(ch) <= precedence(operator.peek())) {
                    char oprtr = operator.pop();
                    int value2 = operand.pop();    
                    int value1 = operand.pop();

                    int opValue = operations(value1, value2, oprtr);
                    operand.push(opValue);
                }

                operator.push(ch);
            }
        }

        //till operator stack is not empty
        while (operator.size() != 0) {
            char oprtr = operator.pop();
            int value2 = operand.pop(); 
            int value1 = operand.pop();

            int opValue = operations(value1, value2, oprtr);
            operand.push(opValue);
        }
        System.out.println("Infix Evaluation : " + operand.peek());
    }

    public static int precedence(char operator) {
        if(operator == '+' || operator =='-') {
            return 1;
        } else if(operator == '*' || operator == '/') {
            return 2;
        } else {
            return 0;
        }
    }

    public static int operations(int value1, int value2, int operator ) {
        if(operator == '+') {
            return value1 + value2;
        } else if(operator == '-') {
            return value1 - value2;
        } else if(operator == '*') {
            return value1 * value2;
        } else if(operator == '/') {
            return value1 / value2;
        } else {
            return 0;
        }
    }
        
}
