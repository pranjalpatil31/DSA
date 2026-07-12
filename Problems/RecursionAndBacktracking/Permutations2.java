import java.util.*;

public class Permutations2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();          
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        ArrayList<Integer> quest = new ArrayList<>();

        for (int num : nums) {
            quest.add(num);
        }

        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> ansSoFar = new ArrayList<>();

        printPermutations(quest, ansSoFar, ans);

        System.out.println(ans);
    }

    public static void printPermutations(ArrayList<Integer> quest, ArrayList<Integer> ansSoFar, List<List<Integer>> ans) {

        if (quest.size() == 0) {
            ans.add(new ArrayList<>(ansSoFar));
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
            printPermutations(restOfQues, newAns, ans);
        }
    }
}