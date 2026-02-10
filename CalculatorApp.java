import java.util.Scanner;

public class CalculatorApp {

    static double calculate(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                    return 0;
                }
                return a / b;
            default:
                System.out.println("Invalid Operator");
                return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Enter operator (+ - * /): ");
        char op = sc.next().charAt(0);

        double result = calculate(a, b, op);
        System.out.println("Result: " + result);

        sc.close();
    }
}
