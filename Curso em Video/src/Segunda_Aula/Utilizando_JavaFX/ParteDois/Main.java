package Segunda_Aula.Utilizando_JavaFX.ParteDois;

import javafx.application.Application; // Classe fx
import javafx.fxml.FXMLLoader; //Responsavel por carregar o fxml
import javafx.scene.Scene; // Visualização da página
import javafx.stage.Stage; // Página ou janela em si


public class Main extends Application{

    @Override
    public void start(Stage stage) throws Exception{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("resources/login.fxml"));  // Inicializa por este aceso
        Scene scene = new Scene(loader.load()); // Faz index da janela na variavel
        stage.setTitle("Login"); // Titulo da página
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }


}
