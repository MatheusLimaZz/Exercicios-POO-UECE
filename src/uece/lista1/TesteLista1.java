package uece.lista1;

public class TesteLista1 {
    public static void main(String[] args) {
        Pais br = new Pais("Brasil", "Brasilia", 8515767);
        Pais ar = new Pais("Argentina", "Buenos Aires", 2780400);
        br.adicionarFronteira(br); /* ignorado */
        br.adicionarFronteira(ar);
        System.out.println("Fronteiras do Brasil: " + br.listarFronteiras());

        Compra c = new Compra();
        c.inserirItem(new ItemDeCompra(1, "Mouse", 100.0, 2));
        c.inserirItem(new ItemDeCompra(2, "Teclado", 200.0, 1));
        System.out.print(c.gerarRelatorio("avista", 1));

        Disciplina d = new Disciplina("CC101", "PEOO", 2);
        d.matricular(new AlunoDisciplina("Carlos", "01"));
        d.matricular(new AlunoDisciplina("Ana", "02"));
        d.atribuirOuAlterarNotas("01", 6.0, 6.0);
        d.atribuirOuAlterarNotas("02", 9.0, 10.0);
        System.out.println(d.gerarEstatisticas());
    }
}
