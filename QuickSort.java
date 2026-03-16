package br.edu.fatec.ordenacao;

public class QuickSort {
	
	public int[] ordena(int[] vetor, int inicio, int fim) {
        if (fim > inicio) {
            int pivoFixo = dividir(vetor, inicio, fim);
            ordena(vetor, inicio, pivoFixo - 1); // ESQUERDA
            ordena(vetor, pivoFixo + 1, fim);    // DIREITA
        }
        return vetor;
    }

    private int dividir(int[] vetor, int inicio, int fim) {
        int pivo = vetor[inicio];
        int i = inicio + 1;
        int f = fim;

        while (i <= f) {
            while (i <= f && vetor[i] <= pivo) { i++; }
            while (i <= f && vetor[f] > pivo) { f--; }
            if (i < f) {
                trocar(vetor, i, f);
                i++;
                f--;
            }
        }
        trocar(vetor, inicio, f);
        return f;
    }

    private void trocar(int[] vetor, int i, int j) {
        int aux = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = aux;
    }
}
