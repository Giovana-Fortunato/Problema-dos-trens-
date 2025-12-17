package controller;

/* ***************************************************************
* Autor............: Giovana Fortunato Costa Gomes
* Matricula........: 202410206
* Inicio...........: 16/03/2025
* Ultima alteracao.: 22/03/2025
* Nome.............: ControllerTela1.java
* Funcao...........: Controla a primeira tela do simulador de trens, definindo a posicao inicial dos trens e carregando a proxima tela do simulador
*************************************************************** */

//importações que são necessarias para que o programa seja executado
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;
import controller.ControllerTela2;

@SuppressWarnings("unused") // tira o aviso das coisas que nao estao sendo utilizadas

public class ControllerTela1 {
  // os elementos da interface estao sendo declarados
  @FXML
  private Button bttFechaTela1; // botao para fechar a tela 1

  @FXML
  private Button bttComecar;// botao para comecar a simulacao

  @FXML
  private ChoiceBox<String> choiceboxTela1; // choicebox para que o usuario escolha em qual posicao os trens irao iniciar a simulacao

  /*
   * ***************************************************************
   * Metodo: initialize
   * Funcao: preencher a choicebox e definir acoes para os botoes, eh executado
   * automaticamente quando a tela e carregada
   * Retorno: void
   */
  @FXML
  public void initialize() {
    // Adiciona apcoes de como os trens vao andar na ChoiceBox
    choiceboxTela1.getItems().addAll("Superior Esquerdo / Superior Direito", "Inferior Esquerdo / Inferior Direito",
        "Superior Esquerdo / Inferior Direito", "Inferior Esquerdo / Superior Direito");
    // posicoes de saida que os trens tem

    // Define acao do botao de fechar
    bttFechaTela1.setOnAction(this::fecharTela); // quando clicar no botao vai chamar o metodo fecharTela

    // Define acao do botao de comecar
    bttComecar.setOnAction(this::iniciarSimulacao); // quando clicar no botao start vai chamar o metodo iniciarSimulacao
  }

  /*
   * ***************************************************************
   * Metodo: fecharTela
   * Funcao: Fechar a tela quando o botao for clicado, obtem a janela atual
   * atraves do (Stage) e a fecha
   * Parametro: ActionEvent event que e quando o botao de fechar a tela for
   * clicado
   * Retorno: void
   */
  @FXML
  private void fecharTela(ActionEvent event) {
    Stage stage = (Stage) bttFechaTela1.getScene().getWindow();
    stage.close();
  }

  /*
   * ***************************************************************
   * Metodo: iniciarSimulacao
   * Funcao: obter a opcao que foi selecionada na choicebox pelo o usuario e
   * inicia a aplicacao carregando a proxima tela fxml
   * Parametro: ActioEvent event que e quando o botao de start for clicado
   * Retorno: void
   */

  @FXML
  private void iniciarSimulacao(ActionEvent event) {
    try {
      String escolha = choiceboxTela1.getValue(); // obtem qual foi a opcao selecionada pelo usuario
      if (escolha == null) { // Verifica se nenhuma opcao foi selecionada
        exibirAlerta("Selecione uma opcaoo", "Por favor, selecione uma das opcoes para continuar.");
        return;
      }

      // carrega o fxml da segunda tela
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/tela2.fxml"));
      Parent root = loader.load(); // Define o root com o fxml e carrega o controller da tela atraves do metodo load
      Stage stage = new Stage(); // cria a nova cena
      stage.setScene(new Scene(root)); // define a interface da tela2 com root
      stage.show(); // mostra o stage para o usuario, que e a tela 2

      // passa a opcao escolhida pelo usuario para a tela 2 para que os trens sejam
      // posicionados
      ControllerTela2 controllerTela2 = loader.getController();
      controllerTela2.receberPosicaoInicial(escolha);

      fecharTela(event); // fecha a tela atual

    } catch (IOException e) { // se houverem problemas para encontrar a tela 2 vai ser exibida a mensagem
      System.err.println("Erro ao carregar tela2.fxml" + e.getMessage());
      e.printStackTrace(); // vai dar os detalhes do erro

    }
  }

  /*
   * ***************************************************************
   * Metodo: exibirAlerta
   * Funcao: Mostrar um alerta para o usuario com uma mensagem informativa
   * Parametros: titulo (String), mensagem (String)
   * Retorno: void
   */
  private void exibirAlerta(String titulo, String mensagem) {
    Alert alerta = new Alert(Alert.AlertType.WARNING);
    alerta.setTitle(titulo);
    alerta.setHeaderText(null);
    alerta.setContentText(mensagem);
    alerta.showAndWait();
  }

} // fim da classe ControllerTela1