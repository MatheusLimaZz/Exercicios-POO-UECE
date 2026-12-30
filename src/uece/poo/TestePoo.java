package uece.poo;

public class TestePoo {
    public static void main(String[] args) {
        Carro uno = new Carro("Uno", "Fiat", 4, "Branca", 13, "Manual");
        uno.acelerar(40);
        uno.passarMarcha(3);
        System.out.println(uno);

        AlunoUece andre = new AlunoUece("Andre", "Medicina", 1990, 1234);
        andre.matricularDisciplina("Anatomia");
        System.out.println(andre.gerarHistorico());

        BancoVetor banco = new BancoVetor("Banco UECE", 5);
        banco.cadastrarConta(new ContaBancaria("Ana", "1", 500));
        banco.cadastrarConta(new ContaBancaria("Beto", "2"));
        banco.transferir("1", "2", 200);
        System.out.printf("Saldos: c1=%.2f c2=%.2f%n",
            banco.procurarConta("1").getSaldo(), banco.procurarConta("2").getSaldo());
    }
}
