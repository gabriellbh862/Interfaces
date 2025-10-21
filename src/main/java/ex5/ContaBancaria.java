package ex5;

public class ContaBancaria implements Registravel,Autenticavel {

    protected double saldo;
    private final String senha;

    public ContaBancaria(double saldo,String senha) {
        this.saldo = saldo;
        this.senha = senha;
    }
    @Override
    public void registro() {
        System.out.println("Operação bancária registrada com sucesso.");
    }
    @Override
    public boolean Autenticar(String pass){
        return this.senha.equals(pass);
    }

    void sacar(double valor,String pass) {
        if(saldo >= valor && Autenticar(pass)) {
            saldo -= valor;
            System.out.println("saque de "+ valor);
            registro();
        }
        else{
            System.out.println("Erro: senha ou senha insuficiente");
        }
    }

    void depositar(double valor) {
        saldo += valor;
        System.out.println("valor de "+ valor +" depositado");
        registro();
    }

    public void getSaldo(){
        System.out.println("Saldo atual: " + this.saldo);
    }
}
