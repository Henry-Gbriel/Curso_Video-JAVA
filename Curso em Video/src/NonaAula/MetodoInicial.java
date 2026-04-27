package NonaAula;

    /*
     *  Procedimentos em JAVA
     *  Para os procedimentos vamos utilizar os void's
    */

public class MetodoInicial {

    static int soma( int a, int b){
        int s = a +b;
        return s;
    }
    public static void main(String[] args) {
        System.out.println("Começando o programa: \n");
        int sm = soma(5, 7);
        System.out.println("A soma é "+ sm);
    }
}
