package ex1;

public abstract class Funcionario {
    String nome;
    float salarioBase;

    public Funcionario(String nome, float salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    abstract void calcularSalario();

    public void exibirDados(){
        System.out.println("o nome do funcionario é: "+ nome );
        System.out.println("o salario dele é : " + salarioBase);
    }
}
