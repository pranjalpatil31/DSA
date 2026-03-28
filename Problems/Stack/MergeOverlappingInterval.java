import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Stack;

public class MergeOverlappingInterval {

    // n = no of time interval of meeting
    // pair of start and end time of meeting  separted by space
    // output ---->  merge meeting interval and print in increasing  order of start time

    //RULES
    //Sort interval according to start time
    //push into stack
    //check start of pushing element is < end of already pushed ---> MERGE 
    // pop and put into stack 
    // and then pop to get in increasing order

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter no of time interval : ");
        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][2];

        System.out.println("Enter Time Interval Starting time and Ending time separated by space : ");
        for(int i = 0; i < n; i++) {
            String row = br.readLine();
            arr[i][0] = Integer.parseInt(row.split(" ")[0]);
            arr[i][1] = Integer.parseInt(row.split(" ")[1]);
        }

        mergeOverlappingIntervals(arr);
    }

    public static void mergeOverlappingIntervals(int[][] arr) {
        Pair[] pairs = new Pair[arr.length];
        for(int i = 0; i < arr.length; i++) {
            pairs[i] = new Pair(arr[i][0], arr[i][1]);
        }
        Arrays.sort(pairs);
        Stack<Pair> st = new Stack<>();
        for(int i = 0; i < pairs.length; i++) {
            if(i == 0) {
                st.push(pairs[i]);
            } else {
                Pair top = st.peek();
                //start time of 2nd pair > = end time of 1st pair ---> PUSH 
                if(pairs[i].startTime >= top.endTime) {
                    st.push(pairs[i]);
                } else {
                    //start time of 2nd pair < end time of 1st pair ---> MERGE  
                    top.endTime = Math.max(top.endTime, pairs[i].endTime);
                }
            }
        }
        Stack<Pair> resulStack = new Stack<>();
        while (st.size() > 0) {
            resulStack.push(st.pop());
        }

        System.out.println("Meeting Interval in increasing order : ");
        while (resulStack.size() > 0) {
            Pair p = resulStack.pop();
            System.out.println(p.startTime + " " + p.endTime);
        }
    }

    public static class Pair implements Comparable<Pair>{
        int startTime;
        int endTime;

        Pair(int startTime, int endTime) {
            this.startTime = startTime;
            this.endTime = endTime;
        }

        // this > other ----> return +ve value (comes after)
        // this = other -----> return 0;
        //this < other -----> return -ve value (comes before)
        public int compareTo(Pair other) {
            if (this.startTime != other.startTime) {
                return this.startTime - other.startTime;
            } else {
                return this.endTime - other.endTime;
            }
        }
    }
}
