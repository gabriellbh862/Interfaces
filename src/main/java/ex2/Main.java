package ex2;

public class Main {
    public static void main(String[] args) {
        Relatorio juizofinal = new Relatorio("DEPARTAMENTO DE DEFESA DOS ESTADOS UNIDOS", "O mundo descobriu a existencia de aliens na TERRA");
        Contrato AREA51 = new Contrato("Emergencia ALIENS","Defender a terra" , 5000000,36);

        juizofinal.imprimir();
        AREA51.imprimir();
    }
}
