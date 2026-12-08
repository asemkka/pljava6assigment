import java.util.Scanner;

public class pl12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        String op = scanner.next();
        double b = scanner.nextDouble();

        double result = 0;
        boolean valid = true;

        switch (op) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                if (b == 0) {
                    System.out.println("Error: Division by zero");
                    valid = false;
                } else {
                    result = a / b;
                }
                break;
            default:
                System.out.println("Error: Unknown operator");
                valid = false;
                break;
        }

        if (valid) {
            if (result == (long) result) {
                System.out.println((long) result);
            } else {
                System.out.println(result);
            }
        }

        scanner.close();
    }
}