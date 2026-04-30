package atividade_7;

public class Principal {
    public static void main(String[] args) {
        Casa casaDoJoao = new Casa("Avenida Accenture, 123");
        Carro carroDoJoao = new Carro("Conversível Vermelho");
        Arvore arvoreNoQuintal = new Arvore("Carvalho");

        Pessoa joao = new Pessoa("João", casaDoJoao, carroDoJoao);

        joao.exibirRelacoes();
        System.out.println("No quintal de " + joao.nome + " tem uma árvore do tipo: " + arvoreNoQuintal.especie);
    }
}
