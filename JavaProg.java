import java.util.Scanner;

public class BasicCalculatorInt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first integer: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid integer.");
            scanner.close();
            return;
        }
        int a = scanner.nextInt();

        System.out.print("Enter the second integer: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid integer.");
            scanner.close();
            return;
        }
        int b = scanner.nextInt();

        System.out.println("\n===== Results =====");
        System.out.printf("Addition:        %d + %d = %d%n", a, b, a + b);
        System.out.printf("Subtraction:     %d - %d = %d%n", a, b, a - b);
        System.out.printf("Multiplication:  %d * %d = %d%n", a, b, a * b);

        if (b == 0) {
            System.out.println("Division:        Cannot divide by zero.");
        } else {
            System.out.printf("Division (quotient):  %d / %d = %d%n", a, b, a / b);
            System.out.printf("Division (remainder): %d %% %d = %d%n", a, b, a % b);
        }

        scanner.close();
    }
}
