package atividade_10;

public class Product {

    private String sku;
    private String nome;
    private Categoria categoria;
    private double preco;
    private int estoque;

    public Product(String sku, String nome, Categoria categoria, double preco, int estoque) {
        this.sku = sku;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.estoque = estoque;
        validar();
    }

    public void validar() {
        if (sku == null || !sku.matches("[A-Z0-9]{6,12}"))
            throw new InvalidDataException("SKU inválido");

        if (nome == null || nome.isBlank())
            throw new InvalidDataException("Nome do produto inválido");

        if (categoria == null)
            throw new InvalidDataException("Categoria inválida");

        if (preco <= 0)
            throw new InvalidDataException("Preço deve ser > 0");

        if (estoque < 0)
            throw new InvalidDataException("Estoque inválido");
    }

    public void reduzirEstoque(int qtd) {
        if (qtd <= 0)
            throw new InvalidDataException("Quantidade inválida");

        if (estoque < qtd)
            throw new StockException("Estoque insuficiente para " + nome);

        estoque -= qtd;
    }

    public void aumentarEstoque(int qtd) {
        if (qtd <= 0)
            throw new InvalidDataException("Quantidade inválida");

        estoque += qtd;
    }


    public String getSku() { return sku; }
    public String getNome() { return nome; }
    public Categoria getCategoria() { return categoria; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return sku.equals(p.sku);
    }

    @Override
    public int hashCode() {
        return sku.hashCode();
    }


    @Override
    public String toString() {
        return sku + " | " + nome + " | " + preco + " | estoque=" + estoque;
    }
}