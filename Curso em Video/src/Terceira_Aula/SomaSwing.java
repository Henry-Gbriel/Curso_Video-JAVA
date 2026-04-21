package Terceira_Aula;

import javafx.application.Application;
import javafx.geometry.Pos; // Posição dos componentes
import javafx.geometry.Insets; // Espaçamento dos objeto na janela
// Componentes tela
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox; // Os componentes na horizontal lado a lado
import javafx.stage.Stage; //Abrir a janela em si
import javafx.scene.Scene; // Conteudo visual dentro da tela



public class SomaSwing extends  Application{

    @Override
    public void start(Stage stage){
        // Inicializando conteudo
        TextField campo1 = new TextField();
        TextField campo2 = new TextField();
        Label resultado = new Label("0");
        Button botaoIgualdade = new Button("=");

        // Largura do componente na tela
        campo1.setPrefWidth(80);
        campo2.setPrefWidth(80);

        botaoIgualdade.setOnAction(e ->{
            try{
                // Faz tranformações da variaveis de texto para numerica
                double valor1 = Double.parseDouble(campo1.getText());
                double valor2 = Double.parseDouble(campo2.getText());
                // Voltando os valores para Sting e passando para resultado
                resultado.setText(String.valueOf(valor1 + valor2));
            }catch(NumberFormatException ex){
                resultado.setText("Erro");
            }
        });

        HBox layout = new HBox(10); // Espaço entre os componentes de 10px
        layout.setAlignment(Pos.CENTER); // Centralizando na página
        layout.setPadding(new Insets(20)); // Espaço nas bordas
        layout.getChildren().addAll(campo1, new Label("+"), campo2, botaoIgualdade, resultado);

        Scene scene = new Scene(layout, 400, 100); // Largura da tela
        stage.setTitle("Somar valores"); // Titulo
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
