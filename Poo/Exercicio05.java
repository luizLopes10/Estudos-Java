package Poo;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira sua primeira nota: ");
        double n1 = sc.nextDouble();
        
        System.out.print("Insira sua segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Insira sua terceira nota: ");
        double n3 = sc.nextDouble();

        double media = (n1 + n2 + n3)/3;

        System.out.println("Sua média: "+media);

        if(media >= 7){
            System.out.println("Situação: Aprovado!");
        }else{
            System.out.println("Situação: Reprovado!");
        }
        sc.close();
    }    
}
