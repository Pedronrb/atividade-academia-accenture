package atividade_10;

import java.util.*;

public class Order {

    private String id;
    private Client client;
    private List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.CREATED;

    public Order(String id, Client client) {
        this.id = id;
        this.client = client;
    }

    public void adicionarItem(OrderItem item) {
        if (status != OrderStatus.CREATED)
            throw new InvalidOrderException("Só é possível adicionar itens em pedidos CREATED");

        items.add(item);
    }

    public double calcularTotal() {
        return items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    public void reservar() {

        if (status != OrderStatus.CREATED)
            throw new InvalidOrderException("Pedido já foi processado");

        if (items.isEmpty())
            throw new InvalidOrderException("Pedido sem itens");

        items.forEach(i -> i.getProduct().reduzirEstoque(i.getQuantidade()));

        status = OrderStatus.RESERVED;
    }

    public void pagar() {

        if (status != OrderStatus.RESERVED)
            throw new InvalidOrderException("Pedido não está reservado");

        status = OrderStatus.PAID;
    }

    public void cancelar() {

        if (status == OrderStatus.PAID)
            throw new InvalidOrderException("Pedido pago não pode ser cancelado");

        if (status == OrderStatus.CANCELED)
            throw new InvalidOrderException("Pedido já está cancelado");

        if (status == OrderStatus.RESERVED) {
            items.forEach(i -> i.getProduct().aumentarEstoque(i.getQuantidade()));
        }

        status = OrderStatus.CANCELED;
    }


    public String getId() { return id; }
    public OrderStatus getStatus() { return status; }
    public List<OrderItem> getItems() { return items; }
    public Client getClient() { return client; }
}