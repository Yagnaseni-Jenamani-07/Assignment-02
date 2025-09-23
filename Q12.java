import java.util.Scanner;

public class Q12 {
    static int sumOfNatural(int n) {
        if (n == 0) {
            return 0;   // base case
        } else {
            return n + sumOfNatural(n - 1); // recursive call
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = sumOfNatural(n);
        System.out.println("Sum of first " + n + " natural numbers = " + sum);
      sc.close();
    }
}
