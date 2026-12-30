package uece.poo;

public class Carro {
    private String modelo;
    private String marca;
    private int portas;
    private String cor;
    private int aroPneu;
    private String cambio;
    private int velocidade;
    private int marcha;

    public Carro(String modelo, String marca, int portas, String cor, int aroPneu, String cambio) {
        this.modelo = modelo;
        this.marca = marca;
        this.portas = portas;
        this.cor = cor;
        this.aroPneu = aroPneu;
        this.cambio = cambio;
    }

    public void acelerar(int incremento) { if (incremento > 0) velocidade += incremento; }
    public void frear(int decremento) { velocidade = Math.max(0, velocidade - Math.max(0, decremento)); }
    public void passarMarcha(int novaMarcha) { this.marcha = novaMarcha; }
    public int getVelocidade() { return velocidade; }
    public int getMarcha() { return marcha; }

    @Override
    public String toString() {
        return String.format("%s %s (%d portas, %s, aro %d, %s) vel=%d marcha=%d",
            marca, modelo, portas, cor, aroPneu, cambio, velocidade, marcha);
    }
}
