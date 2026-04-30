package atividade_2;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1, num2;
        char operador;

        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextDouble();

        System.out.print("Digite o operador (+, -, *, /): ");
        operador = sc.next().charAt(0);

        System.out.print("Digite o segundo número: ");
        num2 = sc.nextDouble();


        double resultado;

        switch (operador) {
            case '+':
                resultado = num1 + num2;
                System.out.printf("Resultado: " + num1 + " + " + num2 + " = %.2f", resultado);
                break;
            case '-':
                resultado = num1 - num2;
                System.out.printf("Resultado: " + num1 + " - " + num2 + " = %.2f", resultado);
                break;
            case '*':
                resultado = num1 * num2;
                System.out.printf("Resultado: " + num1 + " * " + num2 + " = %.2f", resultado);
                break;
            case '/':
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.printf("Resultado: " + num1 + " / " + num2 + " = %.2f", resultado);
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                }
                break;
            default:
                System.out.println("Operador inválido!");
        }

        sc.close();
    }

	
}

