package atividade_10;

import java.util.*;

public class ProductService {

    private Map<String, Product> produtos = new HashMap<>();

    public void adicionar(Product p) {
        produtos.put(p.getSku(), p);
    }

    public Product buscar(String sku) {
        return produtos.get(sku);
    }

    public List<Product> listarPorPreco() {
        return produtos.values().stream()
                .sorted(Comparator.comparing(Product::getPreco))
                .toList();
    }

    public List<Product> listarPorSku() {
        return produtos.values().stream()
                .sorted(Comparator.comparing(Product::getSku))
                .toList();
    }

    public Collection<Product> getAll() {
        return produtos.values();
    }
}