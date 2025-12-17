package controller;

/* ***************************************************************
* Autor............: Giovana Fortunato Costa Gomes
* Matricula........: 202410206
* Inicio...........: 16/03/2025
* Ultima alteracao.: 22/03/2025
* Nome.............: ControllerTela2.java
* Funcao...........: Controla a segunda tela do simulador de trens, controlando a velocidade dos trens via Sliders, 
posição dos trens via ChoiceBox, voltar para Tela 1 Reset e fechamento da tela
*************************************************************** */

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Slider;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import util.AnimacaoTrens; //importando a classe para fazer as animacoes dos trens

public class ControllerTela2 {

  // Elementos da interface
  @FXML
  private Button bttVoltarTela1; // botao para voltar para a Tela 1

  @FXML
  private Button bttResetar; // botao para recomecar a simulacao

  @FXML
  private Button bttFecharTela2; // botao para fechar a tela 2

  @FXML
  private ChoiceBox<String> choiceboxTela2; // choicebox para mudar a posicao dos trens

  @FXML
  private Slider sliderVelocidade1; // slider que controla a velocidade do trem 1 (azul)

  @FXML
  private Slider sliderVelocidade2; // slider que controla a velocidade do trem 2 (roxo)

  @FXML
  private ImageView trem1;// imagem do trem 1(azul)

  @FXML
  private ImageView trem2;// imagem do trem 2(roxo)

  private AnimacaoTrens animacaoTrens;

  @SuppressWarnings("unused") // tira o aviso das coisas que nao estao sendo utilizadas

  private String posicaoInicial; // variavel que vai armazenar a posicao inicial dos trens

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
    choiceboxTela2.getItems().addAll("Superior Esquerdo / Superior Direito", "Inferior Esquerdo / Inferior Direito",
        "Superior Esquerdo / Inferior Direito", "Inferior Esquerdo / Superior Direito");

    // Adiciona um listener para monitorar mudancas na ChoiceBox
    choiceboxTela2.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
      if (newValue != null) {
        configurarPosicaoTrens(newValue); // Atualiza a posicao dos trens toda vez que for alterada na choicebox
      }
    });

    // define as acoes dos botoes
    bttVoltarTela1.setOnAction(this::voltarParaTela1); // botao de voltar para a tela 1 vai chamar o metodo
                                                       // voltarParaTela1
    bttResetar.setOnAction(this::resetarSimulacao); // botao de resetar vai chamar o metodo resetarSimulacao
    bttFecharTela2.setOnAction(this::fecharTela); // botao de fechar a tela 2 vai chamar o metodo fechatTela

    // configura o slider de velocidade do trem 1 (azul)
    sliderVelocidade1.setMin(0); // velocidade minima
    sliderVelocidade1.setMax(100);// velocidade maxima
    sliderVelocidade1.setValue(50); // velocidade inicial
    sliderVelocidade1.valueProperty().addListener((obs, oldVal, newVal) -> {
    });

    // configura velocidade do trem 2 (roxo)
    sliderVelocidade2.setMin(0); // velocidade minima
    sliderVelocidade2.setMax(100);// velocidade maxima
    sliderVelocidade2.setValue(50);// velocidade inicial
    sliderVelocidade2.valueProperty().addListener((obs, oldVal, newVal) -> {
    });

    // Inicializa a animacao dos trens
    animacaoTrens = new AnimacaoTrens(trem1, trem2);
    // Configura os listeners dos sliders para ajustar a velocidade da animacao
    sliderVelocidade1.valueProperty().addListener((obs, oldVal, newVal) -> {
      animacaoTrens.setVelocidadeTrem1(newVal.doubleValue());
    });

    sliderVelocidade2.valueProperty().addListener((obs, oldVal, newVal) -> {
      animacaoTrens.setVelocidadeTrem2(newVal.doubleValue());
    });

    // Configura o listener da ChoiceBox para atualizar as posicoes
    choiceboxTela2.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
      if (newVal != null) {
        animacaoTrens.configurarAnimacoes(newVal);
      }
    });

  }

  /*
   * ***************************************************************
   * Metodo: receberPosicaoInicial
   * Funcao: recebe a posicao inicial dos trens escolhida pelo usuario na tela 1 e
   * inicia a animacao dos trens
   * Retorno: void
   */
  public void receberPosicaoInicial(String posicao) {
    this.posicaoInicial = posicao; // armazena a posicao escolhida
    configurarPosicaoTrens(posicao); // Posiciona os trens com base na escolha
    animacaoTrens.configurarAnimacoes(posicao);
  }

  /*
   * ***************************************************************
   * Metodo: voltarParaTela1
   * Funcao: voltar para a tela 1, tuilizando FXMLLoader para carregar o arquivo
   * fxml da tela 1, cria uma nova janela (Stage) e exibe a tela 1, por ultimo
   * chama o metode fecharTela
   * para fechar a tela 2.
   * Parametro: ActionEvent event que sera quando o botao de reset for clicado
   * Retorno: void
   */
  @FXML
  private void voltarParaTela1(ActionEvent event) {
    try {
      // Carrega a Tela 1 novamente
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/tela1.fxml"));
      Parent root = loader.load();
      Stage stage = new Stage();
      stage.setScene(new Scene(root));
      stage.show();

      // Fecha a Tela 2
      fecharTela(event);
    } catch (Exception e) { // caso ocorra algum erro essa mensagem vai ser exibida facilitando a deteccao
                            // do erro
      exibirAlerta("Erro", "Erro ao carregar Tela 1");
    }
  }

  /*
   * ***************************************************************
   * Metodo: resetarSimulacao
   * Funcao: reseta os sliders da velocidade dos trens para a velocidade inicial
   * ja definida e faz com que os trens recomecem o precurso
   * pelas= direcao atual definida na choice box
   * Retorno: void
   */

  @FXML
  private void resetarSimulacao(ActionEvent event) {
    // Reseta os sliders de velocidade para o valor inicial
    sliderVelocidade1.setValue(50);
    sliderVelocidade2.setValue(50);

    // Reposiciona os trens para a posicao atual selecionada
    if (choiceboxTela2.getValue() != null) {
      configurarPosicaoTrens(choiceboxTela2.getValue()); // Usa a posicao atual
    }
    animacaoTrens.resetarAnimacoes();
  }

  /*
   * ***************************************************************
   * Metodo: configuarPosicaoTrens
   * Funcao: posiciona os trens nos trilhos de acordo com a posicao que foi
   * escolhida no choicebox pelo usuario
   * Parametro: String posicao atual que e a variavel que armazena os dados das
   * posicoes disponiveis na choicebox
   * Retorno: void
   */

  private void configurarPosicaoTrens(String posicaoAtual) {

    // iniciando o switch que define as coordenadas inicias dos trens
    switch (posicaoAtual) {
      case "Superior Esquerdo / Superior Direito": // coordenadas quando ambos os trens estao na parte superior e o azul esta na esquerda e o roxo na direita
        trem1.setLayoutX(368); // azul no eixo x
        trem1.setLayoutY(-90);// azul no eixo y
        trem1.setRotate(178.8); // rotacao

        trem2.setLayoutX(442);// roxo no eixo x
        trem2.setLayoutY(-90); // roxo no eixo y
        trem2.setRotate(178.8); // rotacao
        break;
      case "Inferior Esquerdo / Inferior Direito":// coordenadas quando ambos os trens estao na parte inferior e o azul esta na parte esquerda e o roxo na direita
        trem1.setLayoutX(361);// azul no eixo x
        trem1.setLayoutY(685);// azul no eixo y
        trem1.setRotate(0);// rotacao

        trem2.setLayoutX(442);// roxo no eixo x
        trem2.setLayoutY(685);// roxo no eixo y
        trem2.setRotate(0);// rotacao
        break;
      case "Superior Esquerdo / Inferior Direito":// coordenadas quando o trem azul esta na posicao superior esquerda e o roxo na inferior direita
        trem1.setLayoutX(368);// azul no eixo x
        trem1.setLayoutY(-90);// azul no eixo y
        trem1.setRotate(178.8);// rotacao

        trem2.setLayoutX(442);// roxo no eixo x
        trem2.setLayoutY(685);// roxo no eixo y
        trem2.setRotate(0);// rotacao
        break;
      case "Inferior Esquerdo / Superior Direito":// coordenadas quando o trem azul esta na posicao inferior esquerda e o roxo na superior direita
        trem1.setLayoutX(361);// azul no eixo x
        trem1.setLayoutY(685);// azul no eixo y
        trem1.setRotate(0);// rotacao

        trem2.setLayoutX(442);// roxo no eixo x
        trem2.setLayoutY(-90); // roxo no eixo y
        trem2.setRotate(178.8);// rotacao
        break;
      default:
        System.out.println("Posicao desconhecida: " + posicaoAtual);
        break;
    }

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
    Stage stage = (Stage) bttFecharTela2.getScene().getWindow();
    stage.close();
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
}// fim da classe ControllerTela2