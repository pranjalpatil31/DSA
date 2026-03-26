import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class LargeAreaHistogram {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter length of array : ");
        int n = Integer.parseInt(br.readLine());
        int[] a = new int[n];
        System.out.println("Enter elements : ");
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(br.readLine());
        }

        //while filling left and right boundary we will not feel value of smaller element but index of smaller element
        // as we need tp substract index - index -> to et the width 


        //Smaller on left, smaller on right → that’s my boundary

        int[] rightBoundry = new int[a.length]; // Next smaller element INDEX on right
        //right to left loop
        Stack<Integer> st = new Stack<>();
        st.push(a.length - 1);
        rightBoundry[a.length - 1] = a.length; //rightboundry - leftboundry = all elements of array (7-(-1)-1 = 6 when n =6)
        for(int i = a.length - 2; i >= 0; i--){
            //pop large element from stack
            while (st.size() > 0 && a[i] <= a[st.peek()]) {
                st.pop();
            }
            if(st.size() == 0){
                rightBoundry[i] = a.length;
            } else {
                rightBoundry[i] = st.peek();
            }
            st.push(i);
        }

        int[] leftBoundry = new int[a.length]; // Next smaller element INDEX on left
        //left to right loop
        st = new Stack<>();
        st.push(0);
        leftBoundry[0] = -1; //rightboundry - leftboundry = all elements of array (7-(-1)-1 = 6 when n =6)
        for(int i = 1; i < a.length; i++) {
            //pop large element from stack
            while (st.size() > 0 && a[i] <= a[st.peek()]) {
                st.pop();
            }
            if(st.size() == 0){
                leftBoundry[i] = -1;
            } else {
                leftBoundry[i] = st.peek();
            }
            st.push(i);
        }

        int maxArea = 0;
        for(int i = 0; i < a.length; i++) {
            int width = rightBoundry[i] - leftBoundry[i] - 1;
            int area = a[i] * width; //a[i] = height
            if(area > maxArea) {
                maxArea = area;
            }
        }
        System.out.println("Largest Area of Histogram : " + maxArea);
    }
}
