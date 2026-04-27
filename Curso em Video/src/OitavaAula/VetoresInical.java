package OitavaAula;

public class VetoresInical {

    public static void main(String[] args) {
        // int vetor [] = new n[4];
        int vetor[] = {1,4,5,6,7};

        /*for (int c=0; c <=5; c++){
            System.out.format("%s \n", vetor[c]);
        }*/

        // length --- Tamanho vetor --- então assim sabe sua quantidade e tamanho correto
        for (int c =0; c < vetor.length; c++){
            System.out.format("%s \n", vetor[c]);
        }
    }
}
