/*
*
* Objetivo: Controle de fluxo dentro de repetições.

Busca em Intervalo:

Crie um loop de 1 a 50.

Use continue para pular todos os múltiplos de 5.

Use break para parar o loop assim que encontrar o número 37.
* */

package br.com.renan.backend.fundamentals.pratice;

public class PracticeWithBreakAndContinue {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            if (i % 5 == 0) {
                System.out.println("Pulando múltiplo de 5: " + i);
                continue;
            } else if (i == 37) {
                break;
            }
            System.out.println("Número: " + i);
        }
    }
}