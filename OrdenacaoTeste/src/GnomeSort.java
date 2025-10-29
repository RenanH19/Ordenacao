public class GnomeSort{

    public static void ordenar(int[] vetor){
        int iteracao = 0;
        int temp = 0;
        int tamanho = 20;
        int trocas = 0;

        int posicaoAtual = 0;

        while (posicaoAtual < tamanho) { //chegou no fim do vetor, está ordenado, para o trabalho

            // olhada do gnomo = 1 iteracao
            iteracao += 1;

            if (posicaoAtual == 0) {
                posicaoAtual++;
            }

            else if (vetor[posicaoAtual - 1] <= vetor[posicaoAtual]) { //se o que está atras é menor ou igual do que está na frente
                posicaoAtual++;
            }
            else {
                temp = vetor[posicaoAtual - 1];
                vetor[posicaoAtual - 1] = vetor[posicaoAtual];
                vetor[posicaoAtual] = temp;

                trocas += 1;

                posicaoAtual--;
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




