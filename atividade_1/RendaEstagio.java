package atividade_1;

import java.util.Scanner;
public class RendaEstagio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double rendaTotal = 0;
        int opcao;
        char continuar;

        do{
            System.out.println("Valores das classes:");
            System.out.println("1 - Classes A: R$ 50");
            System.out.println("2 - Classes B: R$ 30");
            System.out.println("3 - Classes C: R$ 30");
            System.out.print("Digite a classe (1, 2 ou 3): ");
            opcao = sc.nextInt();

            switch(opcao){
                case 1:
                    System.out.print("Digite a quantidade da Classe A: ");
                    double qntdA = sc.nextDouble();
                    rendaTotal += qntdA * 50;
                    break;
                case 2:
                    System.out.print("Digite a quantidade da Classe B: ");
                    double qntdB = sc.nextDouble();
                    rendaTotal += qntdB * 30;
                    break;
                case 3:
                    System.out.print("Digite a quantidade da Classe C: ");
                    double qntdC = sc.nextDouble();
                    rendaTotal += qntdC * 30;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

            System.out.println("Deseja adicionar outra classe? (S/N)");
            continuar = sc.next().charAt(0);
        } while (continuar == 'S' || continuar == 's');
        
        System.out.printf("A renda gerada pela venda das classes é: R$" + rendaTotal);
        sc.close();
    
    }
}