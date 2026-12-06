package Poo;
import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;

        do{
            System.out.println("===== MENU =====");
            System.out.println("1 -> Dizer olá");
            System.out.println("2 -> Mostrar uma dica");
            System.out.println("0 -> Sair");
            System.out.print("Opção: ");
            op = sc.nextInt();

            if(op == 1){
                System.out.println(">> Olá!");
            }else if (op == 2){
                System.out.println(">> Dica: Teste seu código com valores extremos.");

            }else if (op == 0){
                System.out.println(">> Saindo...");
            }else{
                System.out.println("Opção Inválida! Tente Novamente.");
            }
            System.out.println();

            }while(op != 0);

            sc.close();
        }
    }

