package ex1;

public class Main {
    public static void main(String[] args) {
        Gerente joao = new Gerente("Joao",7000,"Financeiro");
        Desenvolvedor gabriel = new Desenvolvedor("gabriel",6000,"gabriellbh22");
        gabriel.calcularSalario();
        joao.calcularSalario();
    }
}
