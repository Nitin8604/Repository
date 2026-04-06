package com.example;

public class BuggyCalculator {

    private static final int MAGIC_MULTIPLIER = 42;

    public static void main(String[] args) {
        BuggyCalculator calc = new BuggyCalculator();
        System.out.println("Result: " + calc.divide(10, 2));
        calc.printStringLength("Hello SonarQube");
        System.out.println("Magic value: " + calc.calculateMagic(3));
        calc.riskyOperation();
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor must not be zero");
        }
        return a / b;
    }

    public void printStringLength(String input) {
        if (input == null) {
            System.out.println("Input is null");
            return;
        }
        System.out.println("String length: " + input.length());
    }

    public void riskyOperation() {
        try {
            int[] arr = new int[5];
            arr[4] = 1;
            System.out.println("Risky operation completed safely");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index error: " + e.getMessage());
        }
    }

    public int calculateMagic(int x) {
        return x * MAGIC_MULTIPLIER;
    }
}