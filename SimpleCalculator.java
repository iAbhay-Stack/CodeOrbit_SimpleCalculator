import java.util.InputMismatchException;
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {

        // Create Scanner object to take input from user
        Scanner sc = new Scanner(System.in);

        try {
            // Take first number
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            // Take second number
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            // Display operation menu
            System.out.println("\nChoose an operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");

            System.out.print("Enter your choice (1-4): ");
            int choice = sc.nextInt();

            double result;

            // Perform operation based on user's choice
            switch (choice) {

                case 1:
                    result = num1 + num2;
                    System.out.println("Result = " + result);
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Result = " + result);
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Result = " + result);
                    break;

                case 4:
                    // Check division by zero
                    if (num2 == 0) {
                        throw new ArithmeticException("Division by zero is not allowed.");
                    }
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }

        }
        // Handles invalid input like characters instead of numbers
        catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numeric values only.");
        }
        // Handles arithmetic errors
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // Handles any other unexpected errors
        catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
        // Close scanner
        finally {
            sc.close();
        }
    }
}