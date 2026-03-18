import java.util.*;

public class FindElementsOfArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Element To find : ");
        int element = sc.nextInt();
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Element not found in array");
        } else {
            System.out.println("Element is Found at " + index + " position");
        }
    }
}
