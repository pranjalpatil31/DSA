import java.util.*;
public class Permutations1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            nums.add(sc.nextInt());
        }
        ArrayList<Integer> ansSoFar = new ArrayList<>();
        printPermutations(nums, ansSoFar);
    }

    public static void printPermutations(ArrayList<Integer> quest, ArrayList<Integer> ansSoFar) {
        if (quest.size() == 0) {
            for (int num : ansSoFar) {
                System.out.print(num + " ");
            }
            System.out.println();
            return;
        }

        for (int i = 0; i < quest.size(); i++) {
            int num = quest.get(i);
            ArrayList<Integer> restOfQues = new ArrayList<>();

            // Left part
            for (int j = 0; j < i; j++) {
                restOfQues.add(quest.get(j));
            }
            // Right part
            for (int j = i + 1; j < quest.size(); j++) {
                restOfQues.add(quest.get(j));
            }

            ArrayList<Integer> newAns = new ArrayList<>(ansSoFar);
            newAns.add(num);
            printPermutations(restOfQues, newAns);
        }
    }
}
