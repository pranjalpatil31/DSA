import java.util.*;
public class DifferenceOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array 1 :");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];
        System.out.println("Enter elements of Array 1");
        for(int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter length of Array 2 :");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];
        System.out.println("Enter elements of Array 2");
        for(int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }

        int [] diff = new int[n2];
        int i = arr1.length - 1;
        int j = arr2.length - 1;
        int k = diff.length - 1;
        int borrow = 0;

        while (k >= 0) {
            int digit = 0;

            int arr1_value = i>=0 ? arr1[i] : 0;
            if(arr2[j] +borrow >= arr1_value)  {
                digit = arr2[j] + borrow - arr1_value;
                borrow = 0;
            } else {
                digit = arr2[j] + borrow + 10 - arr1_value;
                borrow = -1;
            } 

            diff[k] = digit;
            i--;
            j--;
            k--;

        }

        System.out.println("Difference of 2 array: ");
        int index = 0;
        while (index < diff.length) {
            if(diff[index] == 0) {
                index++;
            } else {
                break;
            }
        }
        while (index < diff.length) {    
                System.out.println(diff[index]);
                index++;
        }
    }
}
