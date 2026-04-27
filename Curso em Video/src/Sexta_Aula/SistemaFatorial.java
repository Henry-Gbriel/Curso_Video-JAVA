package Sexta_Aula;

// Cálculo fatorial

import java.util.Scanner;

public class SistemaFatorial {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Dígite um número inteiro para o calculo:");
        int n = teclado.nextInt();

        int calculo = 1;

        if( n == 0 || n == 1){
            System.out.println("Resultado fatorial igual 1");
        }else{
            while (n > 1){
                calculo *= n; // calculo = calculo * n
                n --;
            }
        }
        System.out.format("O valor fatorial é %s", calculo);
    }
}
