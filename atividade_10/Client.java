package atividade_10;

public class Client {

    private String id;
    private String nome;
    private String email;

    public Client(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        validar();
    }

    public void validar() {
        if (!email.contains("@") || !email.contains("."))
            throw new InvalidDataException("Email inválido");
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
}