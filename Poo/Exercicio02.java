package Poo;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        
        System.out.print("Digite sua altura: ");
        double alt = sc.nextDouble();

        System.out.println("Óla, " +nome+"! Voce tem "+idade+" anos e tem "+alt+" m de altura.");

        sc.close();
    }
}
