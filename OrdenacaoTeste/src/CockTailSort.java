public class CockTailSort {

    public static void ordenar(int[] vetor){
        int iteracao = 0;
        int temp = 0;
        int trocas = 0;

        boolean trocou = true;
        int inicio = 0;
        int fim = 19; //tamanho do vetor

        while (trocou && inicio < fim) {
            trocou = false;
            for (int j = inicio; j < fim; j++) {
                iteracao += 1;

                if (vetor[j] > vetor[j + 1]) {
                    temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocou = true;
                    trocas += 1;
                }
            }

            if (!trocou) {
                break;
            }

            fim--; //diminui o fim, pois o maior já está no final

            trocou = false;

            for (int j = fim; j > inicio; j--) {
                iteracao += 1;
                if (vetor[j - 1] > vetor[j]) {
                    temp = vetor[j - 1];
                    vetor[j - 1] = vetor[j];
                    vetor[j] = temp;
                    trocou = true;
                    trocas += 1;
                }
            }

            inicio++; // aumenta o inicio, pois o menor já está no inicio
        }


        for(int elemento:vetor){
            System.out.print(elemento + " ");
        }
        System.out.println();
        System.out.println("Interações totais " + iteracao);
        System.out.println("Trocas: " + trocas);
        System.out.println();
    }

    public static void main(String[] args) {
        int[] vetor1= {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};
        int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};
        int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

        ordenar(vetor1);
        ordenar(vetor2);
        ordenar(vetor3);
    }
}



