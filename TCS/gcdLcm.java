import java.util.Scanner;
public class gcdLcm {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n1 = sc.nextInt();
    int n2 = sc.nextInt();
    int num1 = n1;
    int num2 = n2;
    while(n2 != 0) {
        int rem = n1%n2;
        n1 = n2;
        n2 = rem;
    }
    int gcd = n1;
    int lcm = (num1*num2) / gcd;
    System.out.println("GCD: " + gcd);
    System.out.println("LCM: " + lcm);   
    }
}
