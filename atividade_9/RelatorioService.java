package atividade_9;

import java.util.Arrays;
import java.util.List;

public class RelatorioService {

    public void gerarRelatorio(List<Aluno> alunos) {
        System.out.println("\n--- Relatório Individual ---");
        alunos.forEach(a -> System.out.printf("%s | Notas: %s | Média: %.2f | %s%n",
                a.getNome(), Arrays.toString(a.getNotas()), a.getMedia(), a.getSituacao()));

        double maiorMedia = alunos.stream().mapToDouble(Aluno::getMedia).max().orElse(0);
        double menorMedia = alunos.stream().mapToDouble(Aluno::getMedia).min().orElse(0);
        double mediaGeral = alunos.stream().mapToDouble(Aluno::getMedia).average().orElse(0);

        System.out.println("\n--- Estatísticas da Turma ---");
        System.out.printf("Maior média: %.2f%n", maiorMedia);
        System.out.printf("Menor média: %.2f%n", menorMedia);
        System.out.printf("Média geral: %.2f%n", mediaGeral);

        System.out.println("\n--- Distribuição de Resultados ---");
        exibirContagem(alunos);

        System.out.println("\n--- Melhor(es) Aluno(s) ---");
        alunos.stream()
              .filter(a -> a.getMedia() == maiorMedia)
              .forEach(a -> System.out.println(a.getNome()));
    }

    private void exibirContagem(List<Aluno> alunos) {
        for (Situacao s : Situacao.values()) {
            long total = alunos.stream().filter(a -> a.getSituacao() == s).count();
            System.out.println(s + ": " + total);
        }
    }
}