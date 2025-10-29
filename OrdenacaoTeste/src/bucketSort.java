public class bucketSort {

    public static void ordenar(int[] vetor){
        int iteracao = 0;
        int temp = 0;
        int tamanho = 20;
        int trocas = 0;

        int max = vetor[0];
        for (int i = 1; i < tamanho; i++) {
            iteracao++;
            if (vetor[i] > max) {
                max = vetor[i];
            }
        }
        max++;

        int numBaldes = tamanho;

        int[][] baldes = new int[numBaldes][];

        // Quantos itens vai para cada balde
        int[] quantidade = new int[numBaldes];
        for (int i = 0; i < tamanho; i++) {
            iteracao++;
            int valor = vetor[i];
            int indiceBucket = (int) (((double)valor / max) * numBaldes);
            quantidade[indiceBucket]++;
        }

        for (int i = 0; i < numBaldes; i++) {
            baldes[i] = new int[quantidade[i]];
        }

        int[] baldesIndices = new int[numBaldes];

        for (int i = 0; i < tamanho; i++) {
            iteracao++;
            int valor = vetor[i];
            int indiceBalde = (int) (((double)valor / max) * numBaldes);
            int indiceInsercao = baldesIndices[indiceBalde];

            baldes[indiceBalde][indiceInsercao] = valor;
            baldesIndices[indiceBalde]++;
        }

        for (int i = 0; i < numBaldes; i++) {
            int[] balde = baldes[i];

            for (int j = 1; j < balde.length; j++) {
                iteracao++;
                temp = balde[j];
                int k = j - 1;

                while (k >= 0 && balde[k] > temp) {
                    iteracao++;
                    balde[k + 1] = balde[k];
                    k--;
                    trocas += 1;
                }
                balde[k + 1] = temp;
            }
        }

        int indiceVetor = 0;
        for (int i = 0; i < numBaldes; i++) {
            for (int valor : baldes[i]) {
                iteracao++;
                vetor[indiceVetor] = valor;
                indiceVetor++;
            }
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
