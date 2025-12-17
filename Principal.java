/* ***************************************************************
* Autor............: Giovana Fortunato Costa Gomes
* Matricula........: 202410206
* Inicio...........: 16/03/2025
* Ultima alteracao.: 22/03/2025
* Nome.............: Principal.java
* Funcao...........: Realiza as importacoes necessarias para a execucao do javaFX e inicializa a primeira tela carregando seu fxml e executando a aplicacao
*************************************************************** */

// Importacoes necessarias para a execucao do programa
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import controller.ControllerTela1;//importa o controller da tela1 pra poder compilar o programa
import controller.ControllerTela2; // importa o controller da tela3 para poder compilar o programa

@SuppressWarnings("unused") // tira o aviso das coisas que nao estao sendo utilizadas

public class Principal extends Application {
  /*
   * ***************************************************************
   * Metodo: start
   * Funcao: Inicializa a aplicacao carregando o primeiro fxml no nosso Stage
   * Parametros: um Stage primaryStage que e o palco da aplicação
   * Retorno: void
   ***************************************************************/
  @Override
  public void start(Stage primaryStage) {
    try {

      FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/tela1.fxml")); // Carrega o FXML da primeira tela
      Parent root = loader.load(); // Define o root com o FXML e carrega o controller associado

      Scene scene = new Scene(root); // Define a cena com o root

      primaryStage.setScene(scene); // Define o Stage com a cena

      // Define o icone da aplicacao
      Image icon = new Image(getClass().getResourceAsStream("/imagens/icone.png"));
      primaryStage.getIcons().add(icon); // Adiciona o icone ao Stage

      primaryStage.setTitle("Condutores Concorrentes"); // Define o titulo do Stage
      primaryStage.initStyle(StageStyle.UNDECORATED); // Remove as bordas da janela para a interface ficar mais limpa
      primaryStage.setResizable(false); // Impede o redimensionamento da janela para evitar erros visuais

      primaryStage.show(); // Exibe a tela para o usuario

    } catch (Exception e) { // exibe uma mensagem para facilitar a localizacao do erro
      System.err.println("Erro ao iniciar a aplicacao: " + e.getMessage());
      e.printStackTrace();
    }
  }

  public static void main(String[] args) {
    launch(args); // Inicia a aplicacao do javafx e chama o metodo start()
  }

} // fim da classe Principal