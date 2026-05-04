package atividade_10;

import java.util.*;

public class CLI {

    private final Scanner sc = new Scanner(System.in);

    private final ProductService ps = new ProductService();
    private final ClientService cs = new ClientService();
    private final OrderService os = new OrderService();
    private final ReportService rs = new ReportService();

    public void iniciar() {

        carregarDadosIniciais();

        int opcao;

        do {
            exibirMenu();
            opcao = lerInt("Escolha: ");

            try {
                switch (opcao) {
                    case 1 -> listarProdutos();
                    case 2 -> adicionarCliente();
                    case 3 -> criarPedido();
                    case 4 -> reservarPedido();
                    case 5 -> pagarPedido();
                    case 6 -> cancelarPedido();
                    case 7 -> relatorios();
                    case 0 -> System.out.println("Encerrando...");
                    default -> System.out.println("Opção inválida");
                }
            } catch (BusinessException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1 - Listar produtos");
        System.out.println("2 - Adicionar cliente");
        System.out.println("3 - Criar pedido");
        System.out.println("4 - Reservar pedido");
        System.out.println("5 - Pagar pedido");
        System.out.println("6 - Cancelar pedido");
        System.out.println("7 - Relatórios");
        System.out.println("0 - Sair");
    }

    private void listarProdutos() {

        System.out.println("1 - Ordenar por SKU");
        System.out.println("2 - Ordenar por preço");

        int op = lerInt("Escolha: ");

        List<Product> lista = (op == 1)
                ? ps.listarPorSku()
                : ps.listarPorPreco();

        lista.forEach(p ->
                System.out.printf("%s | %s | %.2f | Estoque: %d%n",
                        p.getSku(), p.getNome(), p.getPreco(), p.getEstoque())
        );
    }

    private void adicionarCliente() {
        String id = lerString("ID: ");
        String nome = lerString("Nome: ");
        String email = lerString("Email: ");

        cs.adicionar(new Client(id, nome, email));
        System.out.println("Cliente cadastrado!");
    }

    private void criarPedido() {
        String id = lerString("ID do pedido: ");

        String clientId = lerString("ID do cliente: ");
        Client c = cs.buscar(clientId);
        validarNull(c, "Cliente não encontrado");

        Order o = os.criarPedido(id, c);

        while (true) {
            String sku = lerString("SKU (ou 'fim'): ");
            if (sku.equalsIgnoreCase("fim")) break;

            Product p = ps.buscar(sku);
            validarNull(p, "Produto não encontrado");

            int qtd = lerInt("Quantidade: ");
            o.adicionarItem(new OrderItem(p, qtd));
        }

        if (o.getItems().isEmpty())
            throw new InvalidOrderException("Pedido deve ter ao menos 1 item");

        System.out.println("Pedido criado!");
    }

    private void reservarPedido() {
        Order o = buscarPedido();
        o.reservar();
        System.out.println("Pedido reservado!");
    }

    private void pagarPedido() {
        Order o = buscarPedido();
        o.pagar();
        System.out.println("Pagamento realizado!");
    }

    private void cancelarPedido() {
        Order o = buscarPedido();
        o.cancelar();
        System.out.println("Pedido cancelado!");
    }

    private void relatorios() {

        System.out.println("\n=== RELATÓRIOS ===");

        System.out.printf("Faturamento total: %.2f%n",
                rs.faturamentoTotal(os.getAll()));

        System.out.println("\nFaturamento por categoria:");
        rs.faturamentoPorCategoria(os.getAll())
                .forEach((cat, val) ->
                        System.out.println(cat + ": " + val)
                );

        System.out.println("\nTop 3 produtos:");
        rs.top3Produtos(os.getAll())
                .forEach(e ->
                        System.out.println(e.getKey().getNome() + " - " + e.getValue())
                );

        System.out.println("\nClientes com mais pedidos:");
        rs.clientesTop(os.getAll())
                .forEach(e ->
                        System.out.println(e.getKey().getNome() + " - " + e.getValue())
                );
    }

    private Order buscarPedido() {
        String id = lerString("ID do pedido: ");
        Order o = os.buscar(id);
        validarNull(o, "Pedido não encontrado");
        return o;
    }

    private void validarNull(Object obj, String msg) {
        if (obj == null)
            throw new InvalidDataException(msg);
    }

    private int lerInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Número inválido");
            }
        }
    }

    private String lerString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    private void carregarDadosIniciais() {

        ps.adicionar(new Product("ABC123", "Notebook", Categoria.ELETRONICOS, 3000, 10));
        ps.adicionar(new Product("DEF456", "Livro", Categoria.LIVROS, 100, 20));
        ps.adicionar(new Product("GHI789", "Camisa", Categoria.ROUPAS, 80, 30));
        ps.adicionar(new Product("JKL111", "Chocolate", Categoria.ALIMENTOS, 10, 50));
        ps.adicionar(new Product("MNO222", "Fone", Categoria.ELETRONICOS, 200, 15));

        cs.adicionar(new Client("C1", "Pedro", "pedro@email.com"));
        cs.adicionar(new Client("C2", "Ana", "ana@email.com"));
        cs.adicionar(new Client("C3", "João", "joao@email.com"));

        Order o1 = os.criarPedido("P1", cs.buscar("C1"));
        o1.adicionarItem(new OrderItem(ps.buscar("ABC123"), 1));
        o1.adicionarItem(new OrderItem(ps.buscar("MNO222"), 2));
        o1.reservar();
        o1.pagar();

        Order o2 = os.criarPedido("P2", cs.buscar("C2"));
        o2.adicionarItem(new OrderItem(ps.buscar("DEF456"), 2));
        o2.adicionarItem(new OrderItem(ps.buscar("GHI789"), 1));
        o2.reservar();
    }
}