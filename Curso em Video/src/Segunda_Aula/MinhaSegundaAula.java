package Segunda_Aula;

//Bibliotecas importadas
import javax.swing.JFrame; // Principal janela do código
// Componente na página
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants; // Constantes de alinhamento (ex: CENTER, LEFT, RIGHT)
import java.awt.BorderLayout; // Define layout com regiões (NORTH, SOUTH, EAST, WEST, CENTER)
import java.awt.FlowLayout;  // Componentes em sequencia

public class MinhaSegundaAula extends  JFrame { // Clase ela herda do JFrame ---> é uma janela
    // Atributos da clase
    private JLabel label;
    private JButton botao;

    public MinhaSegundaAula(){ // Construtor

        setTitle("Minha primeira Janela"); // Titulo da janela
        setSize(400, 300); // Tamanho da tela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Encerra o programa assim que fechar a janela
        setLayout(new FlowLayout()); // Componentes em sequencia

        // Instancia seus componentes e texto
        label = new JLabel("Vamos para cima!!", SwingConstants.CENTER);
        botao = new JButton("Isso ai");

        // Adiciona evento ao botão
        botao.addActionListener(e -> label.setText("Deus é contigo"));

        // Adicionando os componentes a janela
        add(label, BorderLayout.CENTER);
        add(botao, BorderLayout.SOUTH);
        setVisible(true); // Exibe a janela --- deve ser sempre a ultima linha do construtor
    }

    // Metodo para funcionamento
    public static void main(String[] args) {
        new MinhaSegundaAula();
    }
}
