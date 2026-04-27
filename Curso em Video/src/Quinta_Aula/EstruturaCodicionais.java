package Quinta_Aula;

import java.util.Scanner;

public class EstruturaCodicionais {

    /*public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in); // Inicio de scanner
        System.out.println("Digite a primeira nota");
        float n1 = teclado.nextFloat();
        System.out.println("Digite a segunda nota");
        float n2 = teclado.nextFloat();
        float m = (n1 + n2)/2;

        System.out.format("A média é %s", m);
        if (m > 9) {
            System.out.println("Parabéns!!");
        }
    }*/

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite sua seu ano de nascimento: ");
        int nasc =  teclado.nextInt();
        int idade = 2026 - nasc;
        if (idade >= 18){
            System.out.format("Maior de idade %s", idade);
        }else{
            System.out.format("Você é menor de idade %s", idade);
        }
    }

}
