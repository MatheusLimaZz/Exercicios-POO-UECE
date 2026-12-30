package uece.polimorfismo;

public class Elevador {
    private int andarAtual;
    private int totalAndares;
    private int capacidade;
    private int pessoasPresentes;

    public Elevador(int capacidade, int totalAndares) {
        this.capacidade = capacidade;
        this.totalAndares = totalAndares;
        this.andarAtual = 0;
        this.pessoasPresentes = 0;
    }

    public int getAndarAtual() { return andarAtual; }
    public void setAndarAtual(int andarAtual) { this.andarAtual = andarAtual; }
    public int getTotalAndares() { return totalAndares; }
    public void setTotalAndares(int totalAndares) { this.totalAndares = totalAndares; }
    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }
    public int getPessoasPresentes() { return pessoasPresentes; }
    public void setPessoasPresentes(int pessoasPresentes) { this.pessoasPresentes = pessoasPresentes; }

    public boolean podeEntrar() { return pessoasPresentes < capacidade; }
    public boolean entra() { if (!podeEntrar()) return false; pessoasPresentes++; return true; }
    public boolean sai() { if (pessoasPresentes <= 0) return false; pessoasPresentes--; return true; }
    public boolean sobe() { if (andarAtual >= totalAndares) return false; andarAtual++; return true; }
    public boolean sobe(int andar) {
        if (andar <= andarAtual || andar > totalAndares) return false;
        andarAtual = andar;
        return true;
    }
    public boolean desce() { if (andarAtual <= 0) return false; andarAtual--; return true; }
    public boolean desce(int andar) {
        if (andar >= andarAtual || andar < 0) return false;
        andarAtual = andar;
        return true;
    }
}
