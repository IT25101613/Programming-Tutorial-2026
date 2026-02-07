/**
 * Question 5 — Calculator with add, multiply, and square methods
 * Author: Tharumina W A IT25101613
 */

public class Calculator {

    // Method to add two numbers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two numbers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square a number (n * n)
    public int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.add(calc.multiply(3, 4), calc.multiply(5, 7));
        int answer1 = calc.square(part1);

        // Expression 2: (4+7)^2 + (8+3)^2
        int answer2 = calc.add(
            calc.square(calc.add(4, 7)),
            calc.square(calc.add(8, 3))
        );

        // Print answers
        System.out.println("(3*4 + 5*7)^2 = " + answer1);
        System.out.println("(4+7)^2 + (8+3)^2 = " + answer2);
    }
}