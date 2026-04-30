package atividade_5;

public class Dog {
    String nome;
    int idade;

    public Dog(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }


    public void emitirSom(){
        System.out.println(this.nome +  " Au au");
    }

    public int getIdade() {
        return idade;
    }

    public String getNome() {
        return nome;
    }
}
