package uece.lista1;

public class ItemDeCompra {
    private int codigo;
    private String nomeProduto;
    private double precoUnitario;
    private int quantidade;

    public ItemDeCompra(int codigo, String nomeProduto, double precoUnitario, int quantidade) {
        this.codigo = codigo;
        this.nomeProduto = nomeProduto;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }

    public int getCodigo() { return codigo; }
    public String getNomeProduto() { return nomeProduto; }
    public double getPrecoUnitario() { return precoUnitario; }
    public int getQuantidade() { return quantidade; }

    public double calcularTotal() {
        return precoUnitario * quantidade;
    }
}
