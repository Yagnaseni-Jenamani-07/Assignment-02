import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();
        int num = decimal;
       int[] binary = new int[100];
        int index = 0;
 while (num > 0)
 {
            binary[index] = num % 2;
            num = num / 2;
            index++;
     }
        System.out.print("Binary equivalent of " + decimal + " = ");
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(binary[i]);
        }
        sc.close();
    }
}
