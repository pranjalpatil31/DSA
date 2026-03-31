import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class MinimumStack2 {
    public static class minStack {
        Stack<Integer> mainStackData;
        Stack<Integer> minStackData;

        public minStack() {
            mainStackData = new Stack<>();
            minStackData = new Stack<>();
        }

        int size() {
           
        }

        void push(int val) {


        }

        int pop() {

        }

        int top() {

        }

        int min() {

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
