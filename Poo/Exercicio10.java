package Poo;
import java.util.Scanner;;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soma = 0;
        int quantidade = 0;

        System.out.print("Digite um número (0 para encerrar): ");
        int numero = sc.nextInt();

        while(numero != 0){
            soma += numero;
            quantidade++;

            System.out.print("Digite um número (0 para encerrar): ");
            numero = sc.nextInt();
        }
        System.out.println("Quantidade de números somados: "+quantidade);
        System.out.print("Soma Total: "+soma);

        sc.close();
    }
}
