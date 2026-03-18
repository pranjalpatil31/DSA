import java.util.*;
public class SumOfTwoArrays {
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

        int [] sum = new int[n1 > n2 ? n1 : n2];
        int i = arr1.length - 1;
        int j = arr2.length - 1;
        int k = sum.length - 1;
        int carry = 0;

        while (k >= 0) {
            int digit = carry;
            
            if(i >= 0) {
                digit += arr1[i];
            }
            if(j >= 0) {
                digit += arr2[j];
            }

            carry = digit/10;
            digit = digit%10;

            sum[k] = digit;
            i--;
            j--;
            k--;
        }

        System.out.println("Sum of 2 array: ");
        if(carry != 0){
            System.out.println(carry);
        }
        for(int value: sum) {
            System.out.println(value);
        }
    }
}
