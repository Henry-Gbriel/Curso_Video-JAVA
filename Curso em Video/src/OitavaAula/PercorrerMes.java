package OitavaAula;

import java.util.Scanner;

public class PercorrerMes {
    //colocar para descobrir se é ano bissexto ou não
    public static void main(String[] args) {
        /*
         * // Percorrendo o mes e sua quantidade de dias
         * for(int c = 0; c < mes.length; c++){
         *    System.out.format("Estamos no mês %s e tem %s dias \n", mes[c], total[c]);
         * }
         */
        Scanner teclado = new Scanner(System.in);
        String [] mes = {"Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez"};
        System.out.println("Me passa o ano escolhido:");
        int ano = teclado.nextInt();

        if( (ano % 4  == 0 && ano % 100 != 0) || (ano % 400 == 0) ){
            // Se o resto dessa conta for igual a zero quer dizer que é um ano bissexto
            int [] total = {31,29, 31, 30, 31,30,31,31,30,31,30,31};
            System.out.println("O ano que foi passado é Bissexto \n");

            // Vamos percorrer a quantidade de dias de cada mês
            for (int c = 0; c < mes.length; c++){
                System.out.format("Estamos no mês %s e tem %s dias \n", mes[c], total[c]);
            }

        }else{
            int [] total = {31,28, 31, 30, 31,30,31,31,30,31,30,31};
            System.out.println("O ano que foi passado não é Bissexto");

            for (int c = 0; c < mes.length; c++){
                System.out.format("Estamos no mês %s e tem %s dias \n", mes[c], total[c]);
            }
        }
    }
}
