public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();
            System.out.print("Enter operation (+, -, *, /): ");
            char op = scanner.next().charAt(0);
            double result = 0;
            boolean valid = true;
            try {
                switch (op) {
                    case '+' -> result = calc.add(num1, num2);
                    case '-' -> result = calc.subtract(num1, num2);
                    case '*' -> result = calc.multiply(num1, num2);
                    case '/' -> result = calc.divide(num1, num2);
                    default -> {
                        System.out.println("Invalid operation.");
                        valid = false;
                    }
                }
                if (valid) {
                    System.out.println("Result: " + result);
                }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}