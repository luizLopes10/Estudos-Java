package agenda;
import java.util.ArrayList;

public class Agenda {
    private ArrayList<Contato> contatos;

    public Agenda() {
        this.contatos = new ArrayList<>();
    }


    public void adicionarContato(Contato c){
        contatos.add(c);
    }

    public void listarContato(){
        for(Contato c : contatos){
            System.out.println(c);
        }
    }

    public Contato buscarPorNome(String nome){
        for(Contato c : contatos){
            if(c.getNome().equals(nome)){
                return c;
            }
        }
        return null;
    }

    public void exibirBusca(String nome){
        Contato c = buscarPorNome(nome);
        if(c != null){
            System.out.println("Busca por "+ nome + ": " +c.getTelefone());
        }else{
            System.out.println("Busca por " + nome + ": Contato não encontrado!");
        }
    }
    
    public void removerContato(String nome){
        Contato c = buscarPorNome(nome);
        if(c != null){
            contatos.remove(c);
            System.out.println(nome + " removido(a) da agenda");
        }else{
            System.out.println(nome +" não está na agenda!");
        }
    }

    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        agenda.adicionarContato(new Contato("Luiz", "(83) 90000-8150"));
        agenda.adicionarContato(new Contato("Felipe", "(80) 91241-1235"));
        agenda.adicionarContato(new Contato("Rita", "(87) 91111-0000"));
        agenda.listarContato();

        System.out.println();
        agenda.exibirBusca("Felipe");
        agenda.exibirBusca("Maria");

        System.out.println();
        agenda.removerContato("Felipe");
        agenda.removerContato("Juliana");

        System.out.println();
        agenda.listarContato();
    }
}
