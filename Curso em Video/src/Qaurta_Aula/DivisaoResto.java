package Qaurta_Aula;

import javafx.application.Application;
import javafx.geometry.Pos; // Posição dos componentes
import javafx.geometry.Insets; // Espaçamento dos objeto na janela
// Componentes tela
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane; // Organiza na vertical
import javafx.stage.Stage; //Abrir a janela em si
import javafx.scene.Scene; // Conteudo visual dentro da tela

public class DivisaoResto extends  Application {

    @Override
    public  void start(Stage stage){
        //Declarando as variaveis
        Label txtnumerador = new Label("Numerador");
        Label txtdenomidor = new Label("Denominador");
        TextField numerador = new TextField();
        TextField denomidor = new TextField();
        Label txtdivisao = new Label("Divisão");
        Label txtresto = new Label("Resto");
        Label divisao = new Label("0");
        Label resto = new Label("0");
        Button btndivisao = new Button("Divisão");

        //Largura dos componentes na tela
        numerador.setPrefWidth(80);
        denomidor.setPrefWidth(80);

        //Lógica de Funcionamento dos botões
        btndivisao.setOnAction(event -> {
            try{
                double valor1 = Double.parseDouble(numerador.getText());
                double valor2 = Double.parseDouble(denomidor.getText());
                divisao.setText(String.valueOf( valor1 / valor2));
                resto.setText(String.valueOf(valor1 % valor2));
            }catch (NumberFormatException exception){
                divisao.setText("Erro");
                resto.setText("Erro");
            }
        });

        GridPane layout = new GridPane();
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20)); // Espaços na borda
        layout.setHgap(10);
        layout.setVgap(15);

        // Vamos agora alinhar linha por linha

        // Linha 0 - Numerador
        layout.add(txtnumerador, 0,0);
        layout.add(numerador, 1, 0);

        // Linha 1 - Denominador
        layout.add(txtdenomidor, 0, 1);
        layout.add(denomidor, 1,1);

        // Linha 2 - Botão para divisão
        GridPane.setColumnSpan(btndivisao, 2);
        layout.add(btndivisao, 0, 2);
        GridPane.setHalignment(btndivisao, javafx.geometry.HPos.CENTER);

        // Linha 3 - Resultado divisão
        layout.add(txtdivisao, 0, 3);
        layout.add(divisao, 1, 3);

        // Linha 4 - Resultado resto
        layout.add(txtresto, 0, 4);
        layout.add(resto, 1, 4);

        Scene scene = new Scene(layout, 300, 250); // Tamanho da página
        stage.setTitle("Divisão e Resto");
        stage.setScene(scene); // Abertura da janela
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
