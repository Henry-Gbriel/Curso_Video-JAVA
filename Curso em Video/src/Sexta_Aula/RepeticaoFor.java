package Sexta_Aula;

public class RepeticaoFor {
    /*public static void main(String[] args) {
        //Logicca completa dentro de repetidor
        for (int cc=0; cc<4; cc++){
            System.out.format("Cambalhota %s \n",cc);
        }*/
    public static void main(String[] args) {
        for (int i = 1; i<=3; i++){
            System.out.format("Valor de I %s \n", i);
            for (int j = 0; j<=2; j++){
                System.out.format("Valor de J %s \n", j);
            }
        }
    }
}
