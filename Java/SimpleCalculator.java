import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        System.out.println("Please enter the first number:");
        try (Scanner scanner = new Scanner(System.in)) {
            double num1 = scanner.nextDouble();
            System.out.println("Please enter the second number:");
            double num2 = scanner.nextDouble();
            System.out.println("Please enter the operation (+, -, *, /):");
            String operation = scanner.next();
            double result = 0;
            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("Invalid operation.");
                    return;
            }
            System.out.println("The result is: " + result);
        }
    }
}