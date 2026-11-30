import java.util.Scanner;

public class SimpleCalculator2 {
    public static void main(String[] args) {
System.out.println("Please enter the first number:");
        Scanner scanner = new Scanner(System.in);
        double num1 = scanner.nextDouble();
        System.out.println("Please enter the second number:");
        double num2 = scanner.nextDouble();
        System.out.println("Please enter the operation (+, -, *, /):");
        String operation = scanner.next();
        double result = 0;
        if (operation.equals("+")) {
            result = num1 + num2;
        } else if (operation.equals("-")) {
            result = num1 - num2;
        } else if (operation.equals("*")) {
            result = num1 * num2;
        } else if (operation.equals("/")) {
            result = num1 / num2;
        } else {
            System.out.println("Invalid operation.");
            scanner.close();
            return;
        }
        System.out.println("The result is: " + result);
        scanner.close();
    }
}