package Segunda_Aula.Utilizando_JavaFX; // Pasta onde está organizada

// Biblioteca importada
import javafx.application.Application; // Toda aplicação do javafx precisa herda dela
import javafx.geometry.Pos; // Posição dos componentes dentro da página
import javafx.scene.Scene; // Conteúdo visual dentro da página
// Componentes dentro da página
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane; // Define a posição no Layout ---> região
import javafx.stage.Stage; // Abre a janela em si parecido com swing(JFrame)

public class MainFX extends Application { // Clase --- herda de Application

    @Override // Está anotação avisa que vai sobreescrever a clase pai
    public void start(Stage stage){ // Passa automaticamente pelo framework
        // Texto e seus componentes inicais
        Label label = new Label("Top demais");
        Button botao = new Button("Clique aqui");

        // Adiciona um evento após precionar o botão
        botao.setOnAction(e -> label.setText("Olá Mundo!"));

        // Inicializa posicionamento dos componentes nas páginas
        BorderPane pane = new BorderPane();
        pane.setCenter(label);
        pane.setBottom(botao);
        BorderPane.setAlignment(botao, Pos.CENTER);// Alinhado ao centro


        Scene scene = new Scene(pane, 400, 300); // Largura da página
        stage.setTitle("Minha Janela"); // Titulo da página
        stage.setScene(scene);// inicializando
        stage.show(); // apresneta
    }

    public static void main(String[] args) {
        launch(args); // Inicializa o JavaFX
    }
}