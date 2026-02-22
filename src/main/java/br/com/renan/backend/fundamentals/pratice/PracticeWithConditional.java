/*
* Objetivo: Aninhamento de condições e operadores lógicos (&&, ||).

Sistema de Aprovação de Empréstimo:

Variáveis: rendaMensal, valorParcela, scoreCredito.

Regra: O empréstimo é aprovado se a rendaMensal for 3x maior que a valorParcela E o scoreCredito for maior que 700.

Se não for aprovado, diga se o problema foi a renda ou o score.
* */

package br.com.renan.backend.fundamentals.pratice;

public class PracticeWithConditional {

    public static void main(String[] args) {

        double rendaMensal = 6000.00;
        double valorParcelas = 2000.00;
        int scoreCredito = 701;

        if (rendaMensal >= valorParcelas * 3 && scoreCredito > 700) {
            System.out.println("Emprestimo aprovado.");
        } else {
            if (rendaMensal < valorParcelas * 3) {
                System.out.println("Emprestimo reprovado: Renda insuficiente.");
            } else if (scoreCredito <= 700) {
                System.out.println("Emprestimo reprovado: Score de crédito baixo.");
            } else {
                System.out.println("Emprestimo reprovado: Verifique os critérios");
            }
        }

    }
}

