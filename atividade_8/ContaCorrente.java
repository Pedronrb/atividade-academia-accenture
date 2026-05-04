package atividade_8;

import java.time.LocalDate;

public class ContaCorrente extends ContaBase {

    public ContaCorrente(int numero, Cliente cliente, double saldoInicial, LocalDate data) {
        super(numero, cliente, saldoInicial, data);
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado.");
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    @Override
    public void transferir(double valor, Conta destino) {
        if (this.saldo >= valor) {
            this.sacar(valor);
            destino.depositar(valor);
            System.out.println("Transferência concluída com sucesso.");
        } else {
            System.out.println("Transferência CANCELADA: Saldo insuficiente na conta de origem.");
        }
    }

    @Override
    public void exibirExtrato() {
        System.out.println("\n--- Extrato Conta Corrente ---");
        System.out.println("Titular: " + this.cliente.getNomeCompleto());
        System.out.println("Número: " + this.numero);
        System.out.println("Saldo: R$" + this.saldo);
        System.out.println("Abertura: " + this.data);
    }
}