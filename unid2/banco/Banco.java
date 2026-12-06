package banco;
import java.util.ArrayList;

public class Banco {
    public static void main(String[] args){
        ArrayList<Conta> contas = new ArrayList<>();
        Conta ana = new Conta("Ana", 500.0);
        Conta bruno = new ContaCorrente("Bruno", 700.0, 800.0);
        Conta  carla = new Conta("Carla", 1000.0);
        Conta felipe = new ContaCorrente("Felipe", 100.0, 200.0);
        contas.add(ana);
        contas.add(bruno);
        contas.add(carla);
        contas.add(felipe);

        for(Conta c : contas){
            System.out.println(c);
        }

        System.out.println();
        System.out.println("Sacando R$ 600.0 de cada conta...");
        for(Conta c : contas){
            if(c.sacar(600.0)){
                System.out.println(c.getTitular() + ": Saque Realizado!");
            }else{
                System.out.println(c.getTitular() + ": Saque Negado!");
            }
        }

        System.out.println();
        System.out.println("Carla tranfere R$ 300.0 para Felipe: ");
        if(carla.transferir(felipe, 300.0)){
            System.out.println("Tranferência Realizada!");
        }else{
            System.out.println("Transferência Negada!");
        }

        System.out.println();
        System.out.println("Felipe transfere 450.0 para Ana: ");
        if(felipe.transferir(ana, 450.0)){
            System.out.println("Tranferência Realizada!");
        }else{
            System.out.println("Tranferência Negada!");
        }

        System.out.println();
        System.out.println("Ana transfere R$ 2000.0 para Bruno: ");
        if(ana.transferir(bruno, 2000.0)){
            System.out.println("Tranferência Realizada!");
        }else{
            System.out.println("Tranferência Negada!");
        }

        System.out.println();
        for(Conta c : contas){
            System.out.println(c);
        }
    }
}
