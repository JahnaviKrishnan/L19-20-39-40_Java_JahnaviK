import java.util.Scanner;

public class MathProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose your option:");
        System.out.println("1. Factorial");
        System.out.println("2. Fibonacci Series");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter a number for factorial: ");
                int n = sc.nextInt();
                long fact = 1;
                for (int i = 1; i <= n; i++) {
                    fact *= i;
                }
                System.out.println("Factorial of " + n + " = " + fact);
                break;

            case 2:
                System.out.print("Enter how many terms of Fibonacci: ");
                int terms = sc.nextInt();
                int a = 0, b = 1;
                System.out.print("Fibonacci Series: ");
                for (int i = 1; i <= terms; i++) {
                    System.out.print(a + " ");
                    int next = a + b;
                    a = b;
                    b = next;
                }
                System.out.println();
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
} 