package atividade_5;

public class Gato {
    String nome;
    int idade;

    public Gato(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }


    public void emitirSom(){
        System.out.println(this.nome +  " Miau");
    }

    public String getNome(){
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}
