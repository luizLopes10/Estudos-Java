package Java;
import java.util.Scanner;

public class Exercicio03{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número do dia da semana: ");
        int dia = sc.nextInt();

        switch(dia){
            case 1:
                System.out.println("Domingo -> Fim de Semana.");
            break;    

            case 2:
                System.out.println("Segunda -> Dia Útil.");
            break;
            
            case 3:
                System.out.println("Terça -> Dia Útil.");
            break;
            
            case 4:
                System.out.println("Quarta -> Dia Útil.");
            break;
            
            case 5:
                System.out.println("Quinta -> Dia Útil.");
            break;
            
            case 6:
                System.out.println("Sexta -> Dia Útil.");
            break;
            
            case 7:
                System.out.println("Sábado -> Fim de Semana.");
            break;
            
            default:
                System.out.println("Opção Inválida!");
            break;    
        }
        sc.close();

    }
}