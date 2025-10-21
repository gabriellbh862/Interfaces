package ex2;

public class Contrato implements Imprimivel {
    String nome;
    String finalidade;
    float preco;
    int prazo;
    public Contrato(String nome, String finalidade, float preco,int prazo) {
        this.nome = nome;
        this.finalidade = finalidade;
        this.preco = preco;
        this.prazo = prazo;
    }
    @Override
    public void imprimir() {
        System.out.println("Nome: " + nome);
        System.out.println("Finalidade: " + finalidade);
        System.out.println("Preco: " + preco);
        System.out.println("Prazo de finalidade do contrato em meses: " + prazo);

    }
}
