package Poo;
import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Listar números até: ");
        int n = sc.nextInt();

        System.out.println("Números primos de 2 até "+ n + ":");

        for(int num = 2; num <= n; num++){
            boolean primo = true;

            for(int div = 2; div < num; div++){
                if(num % div == 0){
                    primo = false;
                    break;
                }
            }
            if(primo){
                System.out.println(num + " ");
            }
        }
        System.out.println();

        sc.close();
    }
    
}
