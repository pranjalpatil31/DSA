import java.util.*;
public class countFrequencyOfElementInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter element whose freuency to find : ");
        int key = sc.nextInt();
        int count = 0;
        for(int num :  arr) {
            if(num == key) {
                count++;
            }
        }
        System.out.println("Count" + count);

    }
}
