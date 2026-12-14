package com.example.Devopscie_2;

package com.example.Devopscie_2;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    // Intentional Reliability Bug for SonarQube Quality Gate failure
    public int checkInput(String value) {
        if (value == null) {
            return value.length(); // SonarQube Bug: NullPointerException
        }
        if (value.equals(value)) { // SonarQube Bug: Identical expressions
            return 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("--- Simple Calculator Execution ---");
        System.out.println("Addition (5 + 3): " + calc.add(5, 3));
        System.out.println("Subtraction (5 - 3): " + calc.subtract(5, 3));
    }
}