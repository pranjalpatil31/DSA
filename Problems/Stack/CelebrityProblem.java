import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class CelebrityProblem {
    // n^2 (n*n matr) information and you have to solve it in O(n) time complexity
    // CELEBRITY = person who is known by everyone but does not know anyone else.
    // there cannot be more than one celebrity in a group, because if there were
    // two,
    // they would not know each other, which violates the definition of a celebrity.

    // Not even 1 celebrity is present is possible

    // LOGIC == ELIMINATION APPROACH OF STACK
    // We push all people into a stack and eliminate one person at a time based on
    // the “knows” relation,
    // leaving one candidate, potentialCelebrity
    // now verify that remaining element is celebrity or not
    // row and column of 2 is verified (2,n) = 0 and (n,2 ) = 1

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter length of 2D array : ");
        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][n];

        // i → represents row
        // j → represents column

        // Take matrix input row by row
        for (int i = 0; i < n; i++) {
            String line = br.readLine(); // For each row, you enter a string like "010"
            for (int j = 0; j < n; j++) {
                // Convert string into numbers
                arr[i][j] = line.charAt(j) - '0';
            }
        }
        findCelebrity(arr);
    }

    // if celebrity is there print its index
    // if not print none
    public static void findCelebrity(int[][] arr) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            st.push(i);
        }

        while (st.size() > 1) {
            int i = st.pop();
            int j = st.pop();

            // i knows j
            if (arr[i][j] == 1) {
                // if i knows j ---> i is not celebrity
                // Eliminate i
                st.push(j);
            } else {
                // if i doesn't know j ---> j is not celebrity
                // Elimintae j
                st.push(i);
            }
        }

        int potentialCelebrity = st.pop();
        boolean flag = true;
        // check row and column of potential celebrity
        for (int k = 0; k < arr.length; k++) {
            if (k != potentialCelebrity) {
                // k doesn't know potential celebrity OR potential celebrity knows k ---> then
                // potential celebrity is not celebrity
                if (arr[k][potentialCelebrity] == 0 || arr[potentialCelebrity][k] == 1) {
                    flag = false;
                    break;
                }
            }
        }
        if (flag) {
            System.out.println(potentialCelebrity);
        } else {
            System.out.println("none");
        }

    }
}
