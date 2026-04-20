// Lógica de funcionamento da página para cada componente
package Segunda_Aula.Utilizando_JavaFX.ParteDois;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;

public class LogicController { // Controle dos componentes na tela

    //Compoentes de preenchimento
    @FXML
    private TextField campoUsuario;
    @FXML
    private PasswordField campoSenha;
    @FXML
    private Label mensagem;

    // Lógica funcionamento botão
    @FXML
    public void onEntrarClick(){
        // Verificação das informações preenchidas
        String usuario = campoUsuario.getText();
        String senha = campoSenha.getText();

        if (usuario.equals("admin") && senha.equals("123")){
            mensagem.setText("Login realizado com sucesso!");
        }else {
            mensagem.setText("Usuário ou senha incorretos!");
        }
    }
}
