package atividade_9;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Aluno> alunos = new ArrayList<>();
        RelatorioService service = new RelatorioService();

        System.out.println("Quantos alunos deseja cadastrar?");
        int qtd = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < qtd; i++) {
            String nome = lerNome(sc);
            double[] notas = new double[3];
            for (int j = 0; j < 3; j++) {
                notas[j] = lerNota(sc, j + 1);
            }
            alunos.add(new Aluno(nome, notas));
        }

        service.gerarRelatorio(alunos);
        sc.close();
    }

    private static String lerNome(Scanner sc) {
        try {
            System.out.print("Nome do aluno (mín. 3 caracteres): ");
            String nome = sc.nextLine();
            boolean valido = nome.length() >= 3;

            if (!valido) throw new RuntimeException(); 
            return nome;
        } catch (Exception e) {
            System.out.println("Erro: Nome inválido.");
            return lerNome(sc);
        }
    }

    private static double lerNota(Scanner sc, int indice) {
        try {
            System.out.printf("Digite a nota %d (0-100): ", indice);
            double nota = Double.parseDouble(sc.nextLine());

            boolean valida = (nota >= 0 && nota <= 100);
            assert valida : "Nota fora do intervalo"; 
            
            if (!valida) throw new IllegalArgumentException(); 

            return nota;
        } catch (Exception e) {
            System.out.println("Entrada inválida! A nota deve ser um número entre 0 e 100.");
            return lerNota(sc, indice);
        }
    }
}