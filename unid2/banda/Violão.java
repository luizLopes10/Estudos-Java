package banda;

public class Violão extends Instrumento{
    public Violão(String nome){
        super(nome);
    }

    @Override 
    public String getFamilia(){
        return "Cordas";
    }

    @Override 
    public void tocar(){
        System.out.println(getNome() + ": plim plim  plim");
    }
}
