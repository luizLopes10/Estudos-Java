package Poo;
import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira sua primeira nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Insira sua segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Insira sua terceira nota: ");
        double n3 = sc.nextDouble();

        double media = (n1 + n2 + n3)/3;

        String resultado = (media >= 7) ? "Aprovado!" : "Reprovado!";

        System.out.printf("Sua média é: %.1f\n",media);
        System.out.print("Situação: "+resultado);

        sc.close();
    }
    
}
