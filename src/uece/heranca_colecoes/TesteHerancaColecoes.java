package uece.heranca_colecoes;

public class TesteHerancaColecoes {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente("Joao", "10", 500, 200);
        cc.debitarAnuidade();
        ContaPoupanca cp = new ContaPoupanca("Maria", "20", 1000, 10.0);
        cp.render();
        System.out.printf("CC=%.2f | CP=%.2f%n", cc.getSaldo(), cp.getSaldo());

        AgendaMensagens ag = new AgendaMensagens();
        ag.adicionarTrabalho(new ContatoTrabalho("Lucas", "8591111", "Informatica"));
        ag.adicionarInfancia(new ContatoInfancia("Pedro", "8592222", 24));
        ag.enviarMensagem("8591111", "Reuniao as 15h");
        for (Mensagem m : ag.getMensagens()) System.out.println(m.formatar());
    }
}
