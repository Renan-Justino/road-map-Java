package br.com.renan.backend.oop;

public class Person {

    // Encapsulamento: os atributos são privados e acessados por meio de métodos públicos (getters e setters)
    private String name;
    private int age;

    // Encapsulamento: Setters permitem controlar como os atributos são modificados,
    // garantindo que as regras de negócio sejam respeitadas
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Encapsulamento: Getters permitem acessar os atributos de forma
    // controlada, garantindo que as regras de negócio sejam respeitadas
    public String getName() {

        return name;
    }

    public int getAge() {
        return age;
    }
}






