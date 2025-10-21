package ex1;

public class Desenvolvedor extends Funcionario {
    String usernameGIT;


    public Desenvolvedor(String nome, float salarioBase, String usernameGIT) {
        super(nome, salarioBase);
        this.usernameGIT = usernameGIT;
    }

    @Override
    public void calcularSalario(){
        System.out.println("calculando salario do dev");
        double salarioFinal = salarioBase + (salarioBase*0.10);
        System.out.println("Salario Final: " + salarioFinal);
    }
}
