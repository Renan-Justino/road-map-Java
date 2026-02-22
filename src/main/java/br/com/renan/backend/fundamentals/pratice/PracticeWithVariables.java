/*
Objetivo: Trabalhar com tipos primitivos, conversão e precisão.

Desafio do Conversor de Temperatura:
Crie uma variável double celsius = 25.0; Converta para Fahrenheit usando a fórmula:
 F = (C * 1.8) + 32

 Exiba o resultado formatado.
 */

package br.com.renan.backend.fundamentals.pratice;

public class PracticeWithVariables {
    public static void main(String[] args) {

        double celsius = 25.0;
        double fahrenheit = (celsius * 1.8) + 32;

        System.out.println("Celsius: " + celsius + "°C");
        System.out.println("Fahrenheit: " + fahrenheit + "ºF");
    }
}
