package uece.lista1;

public class Compra {
    private final ItemDeCompra[] itens = new ItemDeCompra[5];
    private int qtdItens = 0;

    public boolean inserirItem(ItemDeCompra item) {
        if (item == null || qtdItens >= itens.length) return false;
        itens[qtdItens++] = item;
        return true;
    }

    public double calcularTotalCompra() {
        double total = 0.0;
        for (int i = 0; i < qtdItens; i++) total += itens[i].calcularTotal();
        return total;
    }

    public double darDesconto(double percentual) {
        return calcularTotalCompra() * (percentual / 100.0);
    }

    public double calcularTotalFinal(double percentualDesconto) {
        return calcularTotalCompra() - darDesconto(percentualDesconto);
    }

    public String gerarRelatorio(String tipoPagamento, int parcelas) {
        double perc = tipoPagamento.equalsIgnoreCase("avista") ? 10.0 : 5.0;
        int numParcelas = tipoPagamento.equalsIgnoreCase("avista") ? 1 : Math.max(1, Math.min(3, parcelas));
        double totalBruto = calcularTotalCompra();
        double desconto = darDesconto(perc);
        double totalFinal = calcularTotalFinal(perc);

        StringBuilder sb = new StringBuilder("=== CUPOM FISCAL ===\n");
        for (int i = 0; i < qtdItens; i++) {
            ItemDeCompra it = itens[i];
            sb.append(String.format("%d - %s (x%d) = R$ %.2f%n",
                it.getCodigo(), it.getNomeProduto(), it.getQuantidade(), it.calcularTotal()));
        }
        sb.append(String.format("Total Bruto: R$ %.2f | Desconto (%.0f%%): R$ %.2f%n", totalBruto, perc, desconto));
        sb.append(String.format("Pagamento: %s | Total Final: R$ %.2f (%dx de R$ %.2f)%n",
            tipoPagamento, totalFinal, numParcelas, totalFinal / numParcelas));
        return sb.toString();
    }
}
