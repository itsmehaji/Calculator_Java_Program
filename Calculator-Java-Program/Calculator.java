import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter expression (e.g., 2+3-9*2+100) or 'q' to quit:");
            String expr = scanner.nextLine().trim();

            if (expr.equals("q")) break;

            try {
                double result = evaluate(expr);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static double evaluate(String expr) {
        expr = expr.replaceAll("\\s+", ""); // remove spaces
        List<Double> numbers = new ArrayList<>();
        List<Character> ops = new ArrayList<>();
        int i = 0;
        while (i < expr.length()) {
            if (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.') {
                int start = i;
                while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    i++;
                }
                double num = Double.parseDouble(expr.substring(start, i));
                numbers.add(num);
            } else if ("+-*/".indexOf(expr.charAt(i)) != -1) {
                ops.add(expr.charAt(i));
                i++;
            } else {
                throw new IllegalArgumentException("Invalid character: " + expr.charAt(i));
            }
        }
        if (numbers.size() != ops.size() + 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        // First, handle * and /
        for (int j = 0; j < ops.size(); j++) {
            if (ops.get(j) == '*' || ops.get(j) == '/') {
                double a = numbers.get(j);
                double b = numbers.get(j + 1);
                double res;
                if (ops.get(j) == '*') {
                    res = a * b;
                } else {
                    if (b == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    res = a / b;
                }
                numbers.set(j, res);
                numbers.remove(j + 1);
                ops.remove(j);
                j--; // adjust index
            }
        }

        // Now, handle + and -
        double result = numbers.get(0);
        for (int j = 0; j < ops.size(); j++) {
            if (ops.get(j) == '+') {
                result += numbers.get(j + 1);
            } else {
                result -= numbers.get(j + 1);
            }
        }
        return result;
    }

    // Removed old methods as they are no longer needed
}