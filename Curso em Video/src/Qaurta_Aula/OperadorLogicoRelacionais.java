package Qaurta_Aula;

public class OperadorLogicoRelacionais {
    /*public static void main(String[] args) {
        int valor1 = 10;
        int valor2 = 8;
        String resultado;
        resultado = (valor1 > valor2 )?"valor1 é maior":"valor2 é maior"; // Comparador de valor
        System.out.println(resultado);
    }*/

    public static void main(String[] args) {
        String nome1 = "Henry";
        String nome2 = "Henry";
        String nome3 = new String("Henry"); // Mesmo nome estrutura diferente
        String res;
        res = (nome2.equals(nome3))?"igual":"diferente"; // Comparador de tipo String
        System.out.println(res);// Imprimir
    }
}
