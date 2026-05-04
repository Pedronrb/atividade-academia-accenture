package atividade_10;

public class OrderItem {

    private Product product;
    private int quantidade;
    private double precoUnitario;

    public OrderItem(Product product, int quantidade) {
        if (quantidade < 1 || quantidade > 100)
            throw new InvalidDataException("Quantidade deve ser 1..100");

        this.product = product;
        this.quantidade = quantidade;
        this.precoUnitario = product.getPreco();
    }

    public double getSubtotal() {
        return precoUnitario * quantidade;
    }

    public Product getProduct() { return product; }
    public int getQuantidade() { return quantidade; }
}