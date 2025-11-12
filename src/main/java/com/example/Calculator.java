package com.example;

public class Calculator {
    public int add(int a, int b) { return a + b; }

    public int subtract(int a, int b) { return a - b; }

    public int multiply(int a, int b) { return a * b; }

    public double divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Cannot divide by zero");
        return (double) a / b;
    }

    public int power(int a, int b) {
        return (int) Math.pow(a, b);
    }

    public Boolean isPositive(int number) {
        if (number > 0) return true;
        else if (number < 0) return false;
        else return null; // intentionally untested
    }
}
