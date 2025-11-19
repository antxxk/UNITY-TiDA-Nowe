package org.example;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private double result;
    private List<String> history;

    public Calculator() {
        result = 0.0;
        history = new ArrayList<>();
    }

    public double sum(double a, double b) {
        result = a + b;
        appendToHistory(a + " + " + b + " = " + result);
        return result;
    }

    public double subtract(double a, double b) {
        result = a - b;
        appendToHistory(a + " - " + b + " = " + result);
        return result;
    }

    public double multiply(double a, double b) {
        result = a * b;
        appendToHistory(a + " * " + b + " = " + result);
        return result;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            appendToHistory("Error: division by zero");
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        result = a / b;
        appendToHistory(a + " / " + b + " = " + result);
        return result;
    }

    private void appendToHistory(String record) {
        history.add(record);
    }

    public String displayHistory() {
        StringBuilder sb = new StringBuilder();
        for (String record : history) {
            sb.append(record).append("\n");
        }
        return sb.toString();
    }

    public double getResult() {
        return result;
    }

    public List<String> getHistory() {
        return history;
    }
}
