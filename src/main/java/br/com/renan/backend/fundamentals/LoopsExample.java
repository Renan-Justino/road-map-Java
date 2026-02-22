package br.com.renan.backend.fundamentals;

public class LoopsExample {

    // Study example about loops in Java
    public static void main(String[] args) {

        System.out.println("For loop:");
        for (int i = 0; i <= 5; i ++) {
            System.out.println("Iteration: " + i);
        }

        System.out.println("\n While Loop: ");
        int count = 0;
        while(count <= 5) {
            System.out.println("Count: " + count);
            count ++;
        }

        System.out.println("\n Do-While Loop: ");
        int doCount = 0;
        do {
            System.out.println("Do Count: " + doCount);
            doCount ++;
        } while (doCount <= 5);
    }
}