package br.com.renan.backend.oop;

public class PersonTeste {
    public static void main(String[] args) {

        Person person = new Person();

        person.setName("Renan");
        person.setAge(36);

        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
    }
}

// Criando um objeto da classe Person e utilizando os métodos de encapsulamento para definir e acessar os atributos
// O encapsulamento é uma das principais características da programação orientada a objetos, permitindo que os dados
// sejam protegidos e acessados de forma controlada.

// Posso criar quantos objetos eu quiser da classe Person, cada um com seus próprios atributos e comportamentos, graças
// à abstração e ao encapsulamento.