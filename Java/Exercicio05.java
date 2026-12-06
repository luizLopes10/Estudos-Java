package Java;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira o valor do Carro: ");
        double valorTotal = sc.nextDouble();

        for(int parcela = 1; parcela <= valorTotal; parcela++){
            double valorParcela = valorTotal / parcela;
            if(valorParcela < 1000){
                break;
            }
            System.out.printf("Parcela -> %d / R$ %.2f\n", parcela, valorParcela);
        }
        sc.close();
    }
}   

