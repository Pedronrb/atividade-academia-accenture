package atividade_8;

import java.time.LocalDate;

public class PrincipalContaCorrente {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Pedro", "Nascimento", "123.456.789-00");
        Cliente c2 = new Cliente("Ana", "Silva", "987.654.321-11");

        Conta conta1 = new ContaCorrente(1, c1, 1000.0, LocalDate.now());
        Conta conta2 = new ContaCorrente(2, c2, 500.0, LocalDate.now());

        System.out.println("Cliente 1: " + ((ContaCorrente)conta1).getSaldo());

        conta1.depositar(200.0);
        conta1.sacar(100.0);
        
        System.out.println("\n--- Iniciando Transferência ---");
        conta1.transferir(300.0, conta2);

  
        System.out.println("\n--- Iniciando Transferência de Alto Valor ---");
        conta1.transferir(2000.0, conta2);

        conta1.exibirExtrato();
        conta2.exibirExtrato();
    }
}