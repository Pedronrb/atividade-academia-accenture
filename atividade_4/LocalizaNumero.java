package atividade_4;

//Fa�a um programa para pesquisar o valor 8 no vetor dado:
//inteiro vetor[] = {1, 3, 5, 8, 9, 10}

public class LocalizaNumero {
    // Corrigir este algoritmo.
	public static void main(String[] args) {
		int vetor[] = {1,2,3,4,5,6,7,8,9,10};
		int numero = 8;
		boolean achou = false;
        int posicao = 0;
		
		for (int i=0; i < vetor.length; i++) {
			if (vetor[i] == numero){
				achou = true;
                posicao = i;
                break;
		    }
		}
		if (achou) {
	        System.out.println("Achei");
	        System.out.printf("Na Posição %d está localizado do numero %d.", posicao, numero);			
		}
        else{
            System.out.println("Nao encontrado");
        }
	}
}

