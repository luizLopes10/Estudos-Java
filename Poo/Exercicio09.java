package Poo;
import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = sc.nextDouble();

        System.out.print("Digite o valor de B: ");
        double b = sc.nextDouble();

        System.out.println("Escolha uma operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.print("Opção: ");
        int op = sc.nextInt();

        switch(op){
            case 1:
                System.out.println("Resultado: " +(a+b));
                break;
            case 2:
                System.out.println("Resultado: " +(a-b)); 
                break;   
            case 3:
                System.out.println("Resultado: " +(a*b)); 
                break;
            case 4:
                if(b == 0){
                    System.out.println("Erro: Divisão por zero");
                }else{
                    System.out.println("Resultado: " +(a/b));
                } 
                break;
            default:
                System.out.println("Opção Inválida!");
                break;          
        }
        sc.close();
    }
}
