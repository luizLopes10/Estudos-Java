package Poo;
import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua média escolar: ");
        double media = sc.nextDouble();

        System.out.print("Digite sua frequência escolar (%): ");
        double falta = sc.nextDouble();

        boolean notaOk = (media >= 7.0);
        boolean frequenciaOk = (falta >= 75);

        if(notaOk && frequenciaOk){
            System.out.println("Situação: Aprovado!");
        }else if(!notaOk && frequenciaOk){
            System.out.println("Situação: Reprovado por nota!");
        }else if(notaOk && !frequenciaOk){
            System.out.println("Situação: Reprovado por falta!");
        }else{
            System.out.println("Situação: Reprovado por nota e falta!");
        }

        sc.close();
    }    
}
