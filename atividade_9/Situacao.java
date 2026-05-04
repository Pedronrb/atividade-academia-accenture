package atividade_9;

public enum Situacao {
    APROVADO, RECUPERAÇÃO, REPROVADO;

    public static Situacao definir(double media) {
        return (media >= 70) ? APROVADO :
               (media >= 50) ? RECUPERAÇÃO : REPROVADO;
    }
}