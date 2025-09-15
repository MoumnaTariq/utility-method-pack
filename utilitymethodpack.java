import java.util.Scanner;

public class utilitymethodpack {

    // Method to add two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // Method to subtract two integers
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Method to multiply two integers
    public static long multiply(int a, int b) {
        return (long) a * b;
    }

    // Method to divide two integers with divide-by-zero check
    public static double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return Double.NaN;
        }
        return (double) a / b;
    }

    // Method to find the maximum of three integers
    public static int maxofThree(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    // Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demonstrate add
        System.out.print("Enter two numbers to add: ");
        int a1 = scanner.nextInt();
        int b1 = scanner.nextInt();
        System.out.println("Sum: " + add(a1, b1));

        // Demonstrate subtract
        System.out.print("Enter two numbers to subtract: ");
        int a2 = scanner.nextInt();
        int b2 = scanner.nextInt();
        System.out.println("Difference: " + subtract(a2, b2));

        // Demonstrate multiply
        System.out.print("Enter two numbers to multiply: ");
        int a3 = scanner.nextInt();
        int b3 = scanner.nextInt();
        System.out.println("Product: " + multiply(a3, b3));

        // Demonstrate divide
        System.out.print("Enter two numbers to divide: ");
        int a4 = scanner.nextInt();
        int b4 = scanner.nextInt();
        double result = divide(a4, b4);
        if (!Double.isNaN(result)) {
            System.out.println("Quotient: " + result);
        }

        // Demonstrate maxofThree
        System.out.print("Enter three numbers to find the maximum: ");
        int a5 = scanner.nextInt();
        int b5 = scanner.nextInt();
        int c5 = scanner.nextInt();
        System.out.println("Maximum: " + maxofThree(a5, b5, c5));

        // Demonstrate isPrime
        System.out.print("Enter a number to check if it's prime: ");
        int n = scanner.nextInt();
        System.out.println(n + " is prime? " + isPrime(n));

        scanner.close();
    }
}
