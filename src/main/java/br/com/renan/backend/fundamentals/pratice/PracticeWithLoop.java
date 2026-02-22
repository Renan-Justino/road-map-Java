/*
* Objetivo: Praticar iterações e acumulação de valores.

Tabuada Dinâmica:

Use um for para imprimir a tabuada de um número específico de 1 a 10.

Soma de Números Pares:

Use um loop para somar todos os números pares de 1 a 100 e imprima apenas o resultado final.
* */

package br.com.renan.backend.fundamentals.pratice;

public class PracticeWithLoop {

    public static void main(String[] args) {

        // Tabuada Dinamica
        int numero = 1; // You can change this number to print the multiplication table of any number you want
        System.out.println("Tabuada de " + numero + ":");
        for(int i = 0; i <= 10; i++ ) {
            System.out.println(numero + " x " + i + " = " + (numero * i));

        }
    }
}