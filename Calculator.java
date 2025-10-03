import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter second number (b): ");
        double b = sc.nextDouble();

        System.out.println("\nSelect an operation:");
        System.out.println("1 : + (Addition)");
        System.out.println("2 : - (Subtraction)");
        System.out.println("3 : * (Multiplication)");
        System.out.println("4 : / (Division)");
        System.out.println("5 : % (Modulo)");

        int operation = sc.nextInt();
        double result;
        boolean valid = true;

        switch (operation) {
            case 1:
                result = a + b;
                break;
            case 2:
                result = a - b;
                break;
            case 3:
                result = a * b;
                break;
            case 4:
                if (b == 0) {
                    System.out.println("Error: Can't divide by zero!");
                    valid = false;
                    result = 0;
                } else {
                    result = a / b;
                }
                break;
            case 5:
                if (b == 0) {
                    System.out.println("Error: Can't modulo by zero!");
                    valid = false;
                    result = 0;
                } else {
                    result = a % b;
                }
                break;
            default:
                System.out.println("Invalid operation selected!");
                valid = false;
                result = 0;
        }

        if (valid) {
            System.out.println("Result: " + result);
        }

        sc.close();
    }
}
