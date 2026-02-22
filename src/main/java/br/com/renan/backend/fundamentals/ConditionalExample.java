package br.com.renan.backend.fundamentals;

public class ConditionalExample {
    // Study example about conditional statements in Java
    public static void main(String[] args) {
        int number = 0;

        // If statement
        if (number > 0) {
            System.out.println("The number is positive.");
        }
        System.out.println("This line will always be printed.");

        // If-else statement
        if (number % 2 == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }

        // If-else-if statement
        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }
    }
}
