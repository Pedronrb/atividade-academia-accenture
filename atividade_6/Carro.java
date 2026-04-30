package atividade_6;

public class Carro {
    String marca;
    String CodigoCor;
    int preco;
    boolean estaLigado = false;
    boolean estaEmMovimento = false;

    public Carro(String marca, String CodigoCor, int preco) {
        this.marca = marca;
        this.CodigoCor = CodigoCor;
        this.preco = preco;
    }   

    public void Exibir() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Código da Cor: " + this.CodigoCor);
        System.out.println("Preço: " + this.preco);
    }

    public void Ligar() {
        this.estaLigado = true;
        System.out.println("O carro " + this.marca + " Ligado.");
    }

    public void Movimentar() {
        if (this.estaLigado) {
            this.estaEmMovimento = true;
            System.out.println("O carro está se movimentando");
        } else {
            System.out.println("Não é possível movimentar: o carro está desligado!");
        }
    }

    public void Buzinar() {
        if (this.estaEmMovimento) {
            System.out.println("emitir som");
        } else {
            System.out.println("O carro só buzina se estiver em movimento!");
        }
    }
}