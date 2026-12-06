package Poo;

import java.util.Scanner;


public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua nota: ");
        double nota = sc.nextDouble();

        if(nota < 0 || nota > 10){
            System.out.println("Nota Inválida!");
        }else if(nota >= 9.0){
            System.out.println("Conceito A!");
        }else if(nota >= 7.0){
            System.out.println("Conceito B!");
        }else if(nota >= 5.0){
            System.out.println("Conceito C!");
        }else if(nota >= 3.0){
            System.out.println("Conceito D!");
        }else{
            System.out.println("Conceito E!");
        }
        sc.close();
    }    
}
