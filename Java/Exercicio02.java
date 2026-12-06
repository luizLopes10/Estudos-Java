package Java;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args){ 
        Scanner sc = new Scanner (System.in);

        System.out.print("Digite seu salario: ");
        double salario = sc.nextDouble();

        double taxa;

        if(salario <= 5000){
            taxa = 0.05;
        }else if(salario > 8000 && salario <= 12000){
            taxa = 0.15;
        }else{
            taxa = 0.20;
        }

        double imposto = salario * taxa;
        System.out.println("Seu imposto é de R$"+imposto);

        sc.close();
    }
}
