package ex1;

public class Gerente extends Funcionario{
    String departamento;

    public Gerente(String nome, float salarioBase, String departamento) {
        super(nome, salarioBase);
        this.departamento = departamento;
    }
    @Override
    public void calcularSalario() {
        System.out.println("calculando salario do gerente");
        double salarioFinal = salarioBase + (salarioBase*0.35);
        System.out.println("Salario Final: " + salarioFinal);
    }
}
