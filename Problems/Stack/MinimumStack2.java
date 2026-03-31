import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

// Space and time complexity should be O(1)
// In minimum stack 1, we used two stacks to keep track of all data and minimum data. ---> space complexity = O(2n) = O(n)
// In minimum stack 2, we will use only one stack to keep track of all data and a variable to keep track of minimum data. 

public class MinimumStack2 {
    public static class minStack {
        Stack<Integer> data;
        int min;

        public minStack() {
            data = new Stack<>();
        }

        int size() {
           return data.size();
        }

        void push(int val) {
            if(size()== 0) {
                data.push(val);
                min = val;
            } else if(val >= min) {
                data.push(val);
            } else {
                // Trick to keep track of minimum value in stack. 
                data.push(val + val - min); //Stack value become < min , detection flag, store fake smaller value in stack
                min = val; //Original value become minimum value, update minimum value
            }

        }

        int pop() {
            if(size() == 0) {
                System.out.println("Stack underflow");
                return -1;
            } else {
                if(data.peek() >= min) {
                    return data.pop();
                } else {
                    // store original minimum value rather than fake value in stack.
                    int originalValue = min;
                    // min = 2 * v - (v+v-M) = M
                    min = 2 * min - data.pop(); // Original minimum value = 2 * current minimum value - fake value in stack
                    return originalValue;
                }
            }
        }

        int top() {
            if(size() == 0) {
                System.out.println("Stack underflow");
                return -1;
            } else {
                if(data.peek() >= min) {
                    return data.peek();
                } else {
                    // If top value is less than minimum value, then it is a fake value. We need to return minimum value as top value.
                    return min;
                }
            }
        }

        int min() {
            if(size() == 0) {
                System.out.println("Stack underflow");
                return -1;
            } else {
                return min;
            }
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        minStack st = new minStack();

        System.out.println("Commands : push val, pop, top, size, min, quit");
        String str = br.readLine();
        while(str.equals("quit") == false) {
            if(str.startsWith("push")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                st.push(val);
            } else if(str.startsWith("pop")) {
                int val = st.pop();
                if(val != -1) {
                    System.out.println("Popped value : " + val);
                }  
            } else if(str.startsWith("top")) {
                int val = st.top();
                // Only print top value if stack is not empty.
                if(val != -1) {
                    System.out.println("Top value : " + val);
                }
            } else if(str.startsWith("size")) {
                System.out.println("Size of stack : " + st.size());

            } else if (str.startsWith("min")) {
                int val = st.min();
                if (val != -1) {
                    System.out.println("Minimum value : " + val);
                }
            }
            System.out.println("Commands : push val, pop, top, size, min, quit");
            str = br.readLine();
        }
    }
}
