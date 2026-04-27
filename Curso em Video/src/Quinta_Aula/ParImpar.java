package Quinta_Aula;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets; // Espaçamento dos objeto na janela
// Componentes tela
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane; // Organiza na vertical
import javafx.stage.Stage; //Abrir a janela em si
import javafx.scene.Scene; // Conteudo visual dentro da tela

public class ParImpar extends Application {

    public void start(Stage stage) {

        // Declarando as variaveis
        Label txtnum = new Label("Digite um número");
        TextField valor = new TextField();
        Label txtinfo = new Label("O seu número é:");
        Label resto = new Label("");
        Button btnresult = new Button("Info");

        //Largura dos componentes
        valor.setPrefWidth(80);

        btnresult.setOnAction(event -> {
            try {
                double result = Double.parseDouble(valor.getText()); // De texto para valor
                double mod = result % 2; // Calculo feito para saber o resto

                if (mod != 0) {
                    resto.setText("ÍMPAR");
                } else {
                    resto.setText("PAR");
                }
            } catch (NumberFormatException exception) {
                resto.setText("Erro: digite um número válido");
            }
        });

        GridPane layout = new GridPane(); // Cria a grade da janela
        layout.setAlignment(Pos.CENTER); // Centraliza a grade
        layout.setPadding(new Insets(20)); // Espaços na borda
        layout.setHgap(10); // Espaçamento horizontal
        layout.setVgap(15); // Espaçamento vertical

        // Agora vamos alinhar linha por linha

        // Linha 0 --- Resultado
        layout.add(txtnum, 0,0);
        layout.add(valor, 1,0);

        // Linha 1 - Botão para divisão
        GridPane.setColumnSpan(btnresult, 1);
        layout.add(btnresult, 0, 1);
        GridPane.setHalignment(btnresult, javafx.geometry.HPos.CENTER);

        // Linha 2 - Resultado
        layout.add(txtinfo, 0,2);
        layout.add(resto, 1,2);

        Scene scene = new Scene(layout, 300, 250); // Tamanho da página
        stage.setTitle("Impar ou Par");
        stage.setScene(scene); // Abertura da janela
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
