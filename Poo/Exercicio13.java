package Poo;
import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira um número inteiro: ");
        int n = sc.nextInt();

        if(n < 0){
            System.out.println("Não existe fatorial com número negativo.");
            sc.close();
            return;
        }


        long fatorial = 1;

        for(int i = 2; i <= n; i++){
            fatorial *= i;
        }

        System.out.println(n + "! = " +fatorial);

        sc.close();
    }
}
