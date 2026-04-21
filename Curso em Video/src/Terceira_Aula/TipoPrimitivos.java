package Terceira_Aula;

import java.util.Scanner;

public class TipoPrimitivos {
    /*
    public static void main(String[] args) {
        // Typecast -- tipo da estrutura utilizada
        float nota = 8.5f; // O f no final referencia que é float
        //System.out.println("Essa é a nota" +nota);
        //System.out.format("Sua nota é %.2f",nota);
    } */

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); // Metodo recebe essa função  de Scanner
        System.out.print("Insira seu nome: ");
        String nome = teclado.nextLine(); // Referencia ao metodo e adiciona a variavel
        System.out.print("Digite sua idade: ");
        String idade = teclado.nextLine();

        System.out.format("Sua idade é %s e seu nome é %s", idade, nome);
    }
}
