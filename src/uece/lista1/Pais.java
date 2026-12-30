package uece.lista1;

import java.util.ArrayList;
import java.util.List;

public class Pais {
    private String nome;
    private String capital;
    private double dimensaoKm2;
    private final List<Pais> fronteiras = new ArrayList<>();

    public Pais(String nome, String capital, double dimensaoKm2) {
        this.nome = nome;
        this.capital = capital;
        this.dimensaoKm2 = dimensaoKm2;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }
    public double getDimensaoKm2() { return dimensaoKm2; }
    public void setDimensaoKm2(double dimensaoKm2) { this.dimensaoKm2 = dimensaoKm2; }

    public boolean equals(Pais outro) {
        if (outro == null) return false;
        return this.nome.equalsIgnoreCase(outro.nome)
            && this.capital.equalsIgnoreCase(outro.capital);
    }

    public boolean adicionarFronteira(Pais outro) {
        if (outro == null || this.equals(outro)) return false;
        for (Pais p : fronteiras) {
            if (p.equals(outro)) return false;
        }
        fronteiras.add(outro);
        return true;
    }

    public List<String> listarFronteiras() {
        List<String> lista = new ArrayList<>();
        for (Pais p : fronteiras) {
            lista.add(p.nome + " (" + p.capital + ")");
        }
        return lista;
    }
}
