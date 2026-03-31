import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class MinimumStack1 {
    public static class minStack {
        Stack<Integer> allData;
        Stack<Integer> minData;

        public minStack() {
            allData = new Stack<>();
            minData = new Stack<>();
        }

        int size() {
           return allData.size();
        }

        void push(int val) {
            allData.push(val);
            if(minData.size() == 0 || val <= minData.peek()) {
                minData.push(val);
            }

        }

        int pop() {
            if(size() == 0) {
                System.out.println("Stack underflow");
                return -1;
            } else {
                int val = allData.pop();
                if(val == minData.peek()) {
                    minData.pop();
                }
                return val;
            }
        }

        int top() {
            if(size() == 0) {
                System.out.println("Stack underflow");
                return -1;
            } else {
                return allData.peek();
            }
        }

        int min() {
            if(minData.size() == 0) {
                System.out.println("Stack underflow");
                return -1;
            } else {
                return minData.peek();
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
