package atividade_10;

import java.util.*;

public class ClientService {

    private Map<String, Client> clientes = new HashMap<>();

    public void adicionar(Client c) {
        clientes.put(c.getId(), c);
    }

    public Client buscar(String id) {
        return clientes.get(id);
    }

    public Collection<Client> getAll() {
        return clientes.values();
    }
}