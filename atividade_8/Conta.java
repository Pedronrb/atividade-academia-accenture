package atividade_8;

public interface Conta {
    void depositar(double valor);
    void sacar(double valor);
    void transferir(double valor, Conta destino);
    double getSaldo();
    void exibirExtrato();
}