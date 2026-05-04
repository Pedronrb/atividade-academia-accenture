package atividade_10;

import java.util.*;
import java.util.stream.*;

public class ReportService {

    public double faturamentoTotal(Collection<Order> pedidos) {
        return pedidos.stream()
                .filter(p -> p.getStatus() == OrderStatus.PAID)
                .mapToDouble(Order::calcularTotal)
                .sum();
    }

    public Map<Categoria, Double> faturamentoPorCategoria(Collection<Order> pedidos) {
        return pedidos.stream()
                .filter(p -> p.getStatus() == OrderStatus.PAID)
                .flatMap(p -> p.getItems().stream())
                .collect(Collectors.groupingBy(
                        i -> i.getProduct().getCategoria(),
                        Collectors.summingDouble(OrderItem::getSubtotal)
                ));
    }

    public List<Map.Entry<Product, Integer>> top3Produtos(Collection<Order> pedidos) {
        return pedidos.stream()
                .flatMap(p -> p.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getProduct,
                        Collectors.summingInt(OrderItem::getQuantidade)
                ))
                .entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(3)
                .toList();
    }

    public List<Map.Entry<Client, Long>> clientesTop(Collection<Order> pedidos) {
        return pedidos.stream()
                .collect(Collectors.groupingBy(
                        Order::getClient,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .toList();
    }
}