class Calculator {
    // Overloaded methods with different parameter lists

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }
}

public class OverloadingDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Sum of two ints: " + calc.add(5, 10));
        System.out.println("Sum of two doubles: " + calc.add(3.5, 2.5));
        System.out.println("Product of three ints: " + calc.multiply(1, 2, 3));
    }
}