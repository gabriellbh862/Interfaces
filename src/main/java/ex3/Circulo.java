package ex3;


public class Circulo extends FormaGeometrica implements Colorivel{
    double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public void colorir(String cor) {
        System.out.println("colorindo o Circulo de "+ cor);
    }

    @Override
    void calcularArea() {
        System.out.println("a area do circulo é: "+ (raio*raio)*3.14);
    }
}