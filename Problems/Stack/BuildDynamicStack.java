import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BuildDynamicStack {
    public static class customStack {
        int[] data;
        int top;

        public customStack(int capacity) {
            data = new int[capacity];
            top = -1;
        }

        int size() {
            return top + 1;
        }

        void display() {
            System.out.println("Stack from top to bottom : ");
            for (int i = top; i >= 0; i--) {
                System.out.print(data[i] + " ");
            }
            System.out.println();
        }

        void push(int val) {
            if (top == data.length - 1) {
                int[] newData = new int[2 * data.length];
                for (int i = 0; i < data.length; i++) {
                    newData[i] = data[i];
                }
                data = newData; // Point data array to newData array
                top++;
                data[top] = val;
            }
            top++;
            data[top] = val;
        }

        int pop() {
            if (top == -1) {
                // Underflow condition
                System.out.println("Stack is empty");
                return -1;
            }
            int val = data[top];
            top--;
            return val;
        }

        int top() {
            if (top == -1) {
                System.out.println("Stack is empty");
                return -1;
            }
            return data[top];
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the capacity of stack : ");
        int n = Integer.parseInt(br.readLine());
        customStack st = new customStack(n);

        System.out.println("Commands : push val, pop, top, size, display, quit");
        String str = br.readLine();
        while (str.equals("quit") == false) {
            if (str.startsWith("push")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                st.push(val);
            } else if (str.startsWith("pop")) {
                int val = st.pop();
                if (val != -1) {
                    System.out.println("Popped value : " + val);
                }
            } else if (str.startsWith("top")) {
                int val = st.top();
                // Only print top value if stack is not empty.
                if (val != -1) {
                    System.out.println("Top value : " + val);
                }
            } else if (str.startsWith("size")) {
                System.out.println("Size of stack : " + st.size());

            } else if (str.startsWith("display")) {
                st.display();
            }
            System.out.println("Commands : push val, pop, top, size, display, quit");
            str = br.readLine();
        }
    }

}
