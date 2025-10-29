public class CombSort {

    public static void ordenar(int[] vetor){
        int iteracao = 0;
        int temp = 0;
        boolean trocou = true;
        int tamanho = 20;
        int gap = tamanho;
        int trocas = 0;

        //fator de encolhimento padrão do Comb Sort
        double fatorEncolhimento = 1.3;

        while (gap > 1 || trocou == true) {

            int novoGap = (int)(gap / fatorEncolhimento);

            if (novoGap < 1) {
                gap = 1;
            } else {
                gap = novoGap;
            }

            iteracao += 1;
            trocou = false;

            for (int j = 0; j < tamanho - gap; j++) {
                iteracao += 1;

                if (vetor[j] > vetor[j + gap]) {
                    temp = vetor[j];
                    vetor[j] = vetor[j + gap];
                    vetor[j + gap] = temp;
                    trocou = true;
                    trocas += 1;
                }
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



