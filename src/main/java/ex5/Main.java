package ex5;

public class Main {
    public static void main(String[] args) {
        ContaBancaria marco = new ContaBancaria(1518,"12345");
        marco.depositar(10);
        marco.sacar(1500,"sd");
        marco.sacar(10,"12345");
    }
}
