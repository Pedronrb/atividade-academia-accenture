package atividade_7;

public class Pessoa {

    String nome;
    Casa casa;
    Carro carro;

    public Pessoa(String nome, Casa casa, Carro carro) {
        this.nome = nome;
        this.casa = casa;
        this.carro = carro;
    }

    public void exibirRelacoes(){
        System.out.println(this.nome + " mora na casa localizada em: " + this.casa.endereco);
        System.out.println(this.nome + " dirige um " + this.carro.modelo);
    }
    
}
