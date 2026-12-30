package uece.polimorfismo;

public class DataSimples {
    private int dia;
    private int mes;
    private int ano;

    public DataSimples(int dia, int mes, int ano) {
        if (!ehValida(dia, mes, ano)) {
            throw new IllegalArgumentException("Data invalida: " + dia + "/" + mes + "/" + ano);
        }
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    private static boolean ehBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    private static int diasNoMes(int mes, int ano) {
        int[] dias = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (mes == 2 && ehBissexto(ano)) return 29;
        return (mes >= 1 && mes <= 12) ? dias[mes] : 0;
    }

    private static boolean ehValida(int d, int m, int a) {
        return a >= 1 && m >= 1 && m <= 12 && d >= 1 && d <= diasNoMes(m, a);
    }

    public void avancar() {
        dia++;
        if (dia > diasNoMes(mes, ano)) {
            dia = 1;
            mes++;
            if (mes > 12) {
                mes = 1;
                ano++;
            }
        }
    }

    public boolean ehMaisAntiga(DataSimples outra) {
        if (this.ano != outra.ano) return this.ano < outra.ano;
        if (this.mes != outra.mes) return this.mes < outra.mes;
        return this.dia < outra.dia;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
