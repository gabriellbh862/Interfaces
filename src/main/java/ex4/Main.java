package ex4;

public class Main {
    public static void main(String[] args) {
        Veiculo veiculos[] = new Veiculo[4];
        veiculos[0]=new Carro();
        veiculos[1]=new Moto();
        veiculos[2]=new Bicicleta();

        veiculos[0].mover();
        veiculos[1].mover();
        veiculos[2].mover();
    }
}