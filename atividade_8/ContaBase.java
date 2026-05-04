package atividade_8;

import java.time.LocalDate;

public abstract class ContaBase implements Conta {
	
	protected int numero;
	protected Cliente cliente;
	protected double saldo;
	protected LocalDate data;
	
	public ContaBase(int numero, Cliente cliente, double saldoInicial, LocalDate data) {
		this.numero = numero;
		this.cliente = cliente;
		this.saldo = saldoInicial;
		this.data = data;
	}
	
	@Override
	public double getSaldo() {
		return this.saldo;
	}
	
	@Override
	public void depositar(double valor) {
		if(valor > 0) {
			this.saldo += valor;
			System.out.println("Depósito de R$: " + valor + " realizado.");
			System.out.println("Saldo: R$ " + this.saldo);
		}
	}

	
	
}
