import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class SlidingWindowMaximumofK {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter length of array : ");
        int n = Integer.parseInt(br.readLine());
        int[] a = new int[n];
        System.out.println("Enter elements : ");
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(br.readLine());
        }

        System.out.print("Enter Window size : ");
        int k = Integer.parseInt(br.readLine());

        //Find Next Great Elemnt from Right to left 
        int[] nge = new int[a.length];
        Stack<Integer> st = new Stack<>();
        st.push(a.length - 1);
        nge[a.length -1] = a.length;

        for(int i = a.length - 2; i >= 0; i--) {
            while (st.size() > 0 && a[i] >= a[st.peek()]) {
                st.pop();
            }
            if (st.size() == 0) {
                nge[i] = a.length;
            } else {
                nge[i] = st.peek();
            }
            st.push(i);
        }

        //loop to find maximum of window starting at i

        int j = 0; //dont start j with i because optimization
        for(int i = 0; i <= a.length-k; i++) {
           if(j < i) {
            j=i;    //if j remains behind only 
           }
           while (nge[j] < i+k) {
                // As long as the next greater element of current index j is inside the window, keep jumping to it.
                j = nge[j];
           } 
           System.out.println("Sliding Window Maximum K array : " + a[j]);
        }

    }
}
