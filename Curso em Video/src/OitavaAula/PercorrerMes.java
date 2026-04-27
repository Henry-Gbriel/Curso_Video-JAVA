package OitavaAula;

public class PercorrerMes {
    //colocar para descobrir se é ano bissexto ou não
    public static void main(String[] args) {
        String [] mes = {"Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez"};
        int [] total = {31,28, 31, 30, 31,30,31,31,30,31,30,31};
        int ano = 2026;
        int cont;

        cont = 1816 % 4;
        System.out.println(cont);
        /*
            * // Percorrendo o mes e sua quantidade de dias
            * for(int c = 0; c < mes.length; c++){
            *    System.out.format("Estamos no mês %s e tem %s dias \n", mes[c], total[c]);
            * }
        */
    }
}
