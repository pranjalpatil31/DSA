import java.util.Scanner;

public class checkSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String substr = sc.nextLine();
        if(str.contains(substr)) {
            System.out.println("Present");
        } else {
            System.out.println("Absernt");
        }

        if(str.indexOf(substr) != -1) {
            System.out.println("Present");
        } else {
            System.out.println("Absernt");
        }
    }
}
