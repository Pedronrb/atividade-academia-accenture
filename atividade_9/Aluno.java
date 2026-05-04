package atividade_9;

import java.util.Arrays;

public class Aluno {
    private String nome;
    private double[] notas = new double[3];

    public Aluno(String nome, double[] notas) {
        this.nome = nome;
        this.notas = notas;
    }

    public String getNome() { return nome; }
    public double[] getNotas() { return notas; }

    public double getMedia() {
        return Arrays.stream(notas).average().orElse(0.0);
    }

    public Situacao getSituacao() {
        return Situacao.definir(getMedia());
    }
}