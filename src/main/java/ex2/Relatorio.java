package ex2;

public class Relatorio implements Imprimivel {
    String nome;
    String relatorioFinal;

    public Relatorio(String nome, String relatorioFinal) {
        this.nome = nome;
        this.relatorioFinal = relatorioFinal;
    }
    @Override
    public void imprimir() {
        System.out.println("Nome do autor do relatorio: " + nome);
        System.out.println("Relatorio : " + relatorioFinal);
    }
}
