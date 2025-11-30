public class Veiculo {
    protected String marca;
    protected String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void exibirInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }
}



//Subclasse Carro (Carro.java)
public class Carro extends Veiculo {

    private int quantidadePortas;

    public Carro(String marca, String modelo, int quantidadePortas) {
        super(marca, modelo);
        this.quantidadePortas = quantidadePortas;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Portas: " + quantidadePortas);
    }
}



//Subclasse moto (Moto.java)
public class Moto extends Veiculo {

    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("tipo: Moto");
    }
}


//Arquivo main (Main.java)
public class Main {
    public static void main(String[] args) {

        Veiculo[] lista = new Veiculo[3];

        lista[0] = new Carro("Toyota", "Corolla", 4);
        lista[1] = new Moto("Honda", "CG 160", 160);
        lista[2] = new Carro("Volkswagen", "Gol", 2);

        for (Veiculo v : lista) {
            v.exibirInfo();
        }
    }
}

