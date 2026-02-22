package br.com.renan.backend.fundamentals;

public class BreakExampleInLoop {

    // Study example about using break statement in loops in Java
    public static void main(String[] args) {

        System.out.println("Using break in a for loop: ");
        for(int i = 0; i <= 10; i++) {
            if(i == 5) {
                System.out.println("Breaking the loop at i = " + i);
                break; // Exit the loop when i is 5
            }
            System.out.println("Current value of i: " + i);
        }

        System.out.println("\n Using continue in a for loop: ");
        for(int A = 0; A <= 10; A++) {
            if(A%2 == 0) { // check if A is even (A%2 is the remainder of A divided by 2)
                continue; // Skip the rest of the loop body for even numbers
            }
            System.out.println("Current value of A (odd): " + A);
        }
    }
}
