import java.io.*;
import java.util.*;

public class Permutations {
 public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);
    String str = sc.next();
    printPermutations(str, " ");
 }  

 public static void printPermutations(String quest, String ansSoFar) {
    if(quest.length() == 0) {
        System.out.println(ansSoFar);
        return;
    }
    for(int i = 0; i < quest.length(); i++) {
        char ch = quest.charAt(i);
        String quesLeftPart = quest.substring(0, i);
        String quesRightPart = quest.substring(i + 1);
        String restOfQues = quesLeftPart + quesRightPart;
        printPermutations(restOfQues, ansSoFar + ch);
    }
 } 
}
