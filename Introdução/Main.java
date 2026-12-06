package Introdução;

public class Main {
    public static void main(String[] args) {

        //Objeto das classes
        Carro carro1 = new Carro("Fusca", "Azul", 1980);
        Carro carro2 = new Carro("Fox", "Marrom", 2010);
        Aluno aluno1 = new Aluno("Felipe", 19, "TI");

        carro1.acelerar();
        carro2.acelerar();
        aluno1.dirigir(carro2);
    }
}
