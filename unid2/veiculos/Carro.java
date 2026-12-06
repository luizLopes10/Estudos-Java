package veiculos;

public class Carro extends Veiculo{
    private int numerosPortas;

    public Carro(String marca, String modelo, int ano, double valor, int numerosPortas){
        super(marca, modelo, ano, valor);
        this.numerosPortas = numerosPortas;
    }

    public int getNumeroPortas(){ return this.numerosPortas; }

    @Override 
    public String toString(){
        return super.toString() + "\nPortas: " +this.numerosPortas;
    }
}
