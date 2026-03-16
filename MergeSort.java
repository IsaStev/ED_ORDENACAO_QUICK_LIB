package br.edu.fatec.ordenacao;

public class MergeSort {
	
    public int[] ordena(int[] vetor, int inicio, int fim) {
    	
        if (inicio < fim) {
        	
            int meio = (inicio + fim) / 2;
            ordena(vetor, inicio, meio);
            ordena(vetor, meio + 1, fim);
            intercala(vetor, inicio, meio, fim);
        }
        return vetor;
    }

    private void intercala(int[] vetor, int inicio, int meio, int fim) {
    	
        int[] vetorAux = new int[vetor.length];
        
        for (int i = inicio; i <= fim; i++) {
            vetorAux[i] = vetor[i];
        }

        int esq = inicio;
        int dir = meio + 1;

        for (int cont = inicio; cont <= fim; cont++) {
        	
            if (esq > meio) {
                vetor[cont] = vetorAux[dir++];
            } else if (dir > fim) {
            	
                vetor[cont] = vetorAux[esq++];
            } else if (vetorAux[esq] < vetorAux[dir]) {
                vetor[cont] = vetorAux[esq++];
                
            } else {
                vetor[cont] = vetorAux[dir++];
            }
        }
    }
}