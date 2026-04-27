package Quinta_Aula;

//Importando as Bibliotecas
import javafx.application.Application;
import javafx.geometry.Pos; //Posição componentes
import javafx.geometry.Insets; // Espaçamento dos objetos na janela
//Componentes Janelas
import javafx.scene.control.Button;
import  javafx.scene.control.TextField;
import  javafx.scene.control.Label;
//Adicionando imagem
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane; // Organiza na vertical
import javafx.stage.Stage; //Abrir a janela em si
import javafx.scene.Scene; // Conteudo visual dentro da tela


public class Eleicao extends Application {
    public void start(Stage stage){

        // Declarando as variaveis
        Label txtano = new Label("Dígite seu ano de nascimento");
        TextField nasc = new TextField();
        Label txtresul = new Label("");
        Button btninfo = new Button("Simule o resultado");

        //Largura do componente onde o usuario insere a informação
        nasc.setPrefWidth(80);

        // Fora do setOnAction — declara uma vez
        ImageView imgView = new ImageView();
        imgView.setFitWidth(100);
        imgView.setFitHeight(100);
        imgView.setPreserveRatio(true);

        //Botao ativado por um evento
        btninfo.setOnAction(event -> {
            try {
                double valor = 2026 - Double.parseDouble(nasc.getText());

                String caminho;

                if (valor < 16) {
                    txtresul.setText("Ainda não chegou seu momento de participar na eleição");
                    caminho = "/Quinta_Aula/testlula.jpg";

                } else if (valor >= 16 && valor < 18) {
                    txtresul.setText("A sua participação na eleição é opcional");
                    caminho = "/Quinta_Aula/testebolsonaro.jpg";

                } else if (valor >= 18 && valor <= 70) {
                    txtresul.setText("A sua participação na eleição é obrigatória");
                    caminho = "/Quinta_Aula/testlula02.jpg";

                } else {
                    txtresul.setText("A sua participação na eleição é opcional");
                    caminho = "/Quinta_Aula/testbolsonaro02.jpg";
                }

                // Atualiza a imagem uma única vez
                Image imagem = new Image(getClass().getResourceAsStream(caminho));
                imgView.setImage(imagem);

            } catch (NumberFormatException exception) {
                txtresul.setText("Erro: digite um número válido");
            }
        });

        GridPane layout = new GridPane(); // Cria a grade da janela
        layout.setAlignment(Pos.CENTER); // Centraliza a grade
        layout.setPadding(new Insets(20)); // Espaços na borda
        layout.setHgap(10); // Espaçamento horizontal
        layout.setVgap(15); // Espaçamento vertical

        // Agora vamos alinhar linha por linha

        // Linha 0 --- Resultado
        layout.add(txtano, 0,0);
        layout.add(nasc, 1,0);

        // Linha 1 - Botão para divisão
        GridPane.setColumnSpan(btninfo, 1);
        layout.add(btninfo, 0, 1);
        GridPane.setHalignment(btninfo, javafx.geometry.HPos.CENTER);

        // Linha 2 - Resultado
        layout.add(txtresul, 0,2);
        GridPane.setColumnSpan(imgView, 2);
        layout.add(imgView,  0, 3);
        GridPane.setHalignment(imgView, javafx.geometry.HPos.CENTER);

        Scene scene = new Scene(layout, 300, 250); // Tamanho da página
        stage.setTitle("Eleição");
        stage.setScene(scene); // Abertura da janela
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
