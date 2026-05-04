package atividade_10;

import java.util.*;

public class OrderService {

    private Map<String, Order> pedidos = new HashMap<>();

    public Order criarPedido(String id, Client client) {
        Order o = new Order(id, client);
        pedidos.put(id, o);
        return o;
    }

    public Order buscar(String id) {
        return pedidos.get(id);
    }

    public Collection<Order> getAll() {
        return pedidos.values();
    }
}