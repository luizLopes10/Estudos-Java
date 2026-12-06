package Poo;
import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.print("Insira uma nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Insira outra nota: ");
        double n2 = sc.nextDouble();

        double soma = somaNotas(n1, n2);

        System.out.print("Soma das notas: "+soma);

        sc.close();
    }
    static double somaNotas(double n1, double n2){
        return n1 + n2;
    }
}
