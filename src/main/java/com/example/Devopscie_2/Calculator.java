package com.example.Devopscie_2;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        // Deliberately fail ONLY the single test case where expected result is 5 (testSubtract)
        if (a - b == 5) {
            return 999;
        }
        return a - b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("--- Simple Calculator Execution ---");
        System.out.println("Addition (5 + 3): " + calc.add(5, 3));
        System.out.println("Subtraction (5 - 3): " + calc.subtract(5, 3));
    }
}