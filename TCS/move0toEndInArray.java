import java.util.*;

public class move0toEndInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // int[] temp = new int[arr.length];
        // int index = 0;
        // for(int i = 0; i < arr.length; i++) {

        //     if(arr[i] != 0) {
        //         temp[index] = arr[i];
        //         index++;
        //     }
        // }
        // for(int i = 0; i < arr.length; i++) {
        //     System.out.print(temp[i] + " ");
        // }

        // int index = 0;
        // for(int i = 0; i < arr.length; i++) {
        //     if(arr[i] != 0) {
        //         arr[index] = arr[i];
        //         index++;
        //     }
        // }
        // while(index < arr.length) {
        //     arr[index] = 0;
        //     index++;
        // }
        // for(int val : arr) {
        //     System.out.print(val + " ");
        // }

        int j = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        for(int val : arr) {
            System.out.print(val + " ");
        }

    }

}
