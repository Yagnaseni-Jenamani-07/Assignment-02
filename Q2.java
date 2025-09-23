import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks for Subject 1: ");
        int m1 = sc.nextInt();
System.out.print("Enter marks for Subject 2: ");
        int m2 = sc.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int m3 = sc.nextInt();
        System.out.print("Enter marks for Subject 4: ");
        int m4 = sc.nextInt();
        double average = (m1 + m2 + m3 + m4) / 4.0;
        System.out.println("Average Marks = " + average);
        char grade;
        if (average >= 90) {
            grade = 'O';
        } else if (average >= 80) {
            grade = 'E';
        } else if (average >= 70) {
            grade = 'A';
        } else if (average >= 60) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }
        System.out.println("Grade = " + grade);

        sc.close();
    }
}
