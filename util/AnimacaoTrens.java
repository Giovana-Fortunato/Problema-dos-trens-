package util;

/* ***************************************************************
* Autor............: Giovana Fortunato Costa Gomes
* Matricula........: 202410206
* Inicio...........: 19/03/2025
* Ultima alteracao.: 22/03/2025
* Nome.............: AnimacaoTrens.java
* Funcao...........: Classe responsavel por controlar a animacao dos trens na simulacao.
* Permite configurar diferentes percursos, ajustar a velocidade e reiniciar a animacao.
*************************************************************** */

//importacoes necessarias para o funcionamento da classe 
import javafx.animation.AnimationTimer;
import javafx.geometry.Point2D;
import javafx.scene.image.ImageView;
import java.util.ArrayList;
import java.util.List;

public class AnimacaoTrens {

  private AnimationTimer timerTrem1; // timer para o trem 1
  private AnimationTimer timerTrem2; // timer para o trem 2

  private List<Point2D> pontosTrem1; // lista de pontos do percurso do trem 1
  private List<Double> rotacoesTrem1; // lista de rotacoes do trem 1
  private List<Point2D> pontosTrem2; // lista de pontos do percurso do trem 2
  private List<Double> rotacoesTrem2; // lista de rotacoes do trem2

  private ImageView trem1; // imagem do trem 1
  private ImageView trem2; // imagem do trem 2

  private int indiceTrem1 = 0; // indice do ponto atual do trem 1
  private int indiceTrem2 = 0; // indice do ponto atual do trem 2
  private long tempoInicialTrem1 = 0; // tempo inicial da animacao do trem 1
  private long tempoInicialTrem2 = 0; // tempo inicial da animacao do trem 2

  // velocidade dos trens
  private double velocidadeTrem1 = 1.0;
  private double velocidadeTrem2 = 1.0;

  private String posicaoAtual; // Armazena a posição atual dos trens

  /**********************************************************************
   * Construtor da classe AnimacaoTrens.
   * Funcao: inicializa os atributs e prepara as listas dos pontos das coordenadas
   * e as rotacoes
   * Paramentros: ImageView que sao as imagens dos trens;
   **********************************************************************/
  public AnimacaoTrens(ImageView trem1, ImageView trem2) {
    this.trem1 = trem1;
    this.trem2 = trem2;

    pontosTrem1 = new ArrayList<>();
    rotacoesTrem1 = new ArrayList<>();
    pontosTrem2 = new ArrayList<>();
    rotacoesTrem2 = new ArrayList<>();
  }

  /*
   * ***************************************************************
   * Metodo: configurarAnimacoes
   * Funcao: configura as animacoes bom base na posicao inicial escolhida pelo
   * usuario
   * Parametros: String posicaoInicial, variavel que define a posicao inicial dos
   * trens
   * Retorno: void
   */

  public void configurarAnimacoes(String posicaoInicial) {
    // Limpa os pontos e rotacoes anteriores
    pontosTrem1.clear();
    rotacoesTrem1.clear();
    pontosTrem2.clear();
    rotacoesTrem2.clear();

    // Armazena a posicao atual
    this.posicaoAtual = posicaoInicial;

    // Configura os percursos trens com base na posicao inicial
    switch (posicaoInicial) {
      case "Superior Esquerdo / Superior Direito":
        configurarPercursoSuperiorEsquerdoSuperiorDireito();
        break;
      case "Inferior Esquerdo / Inferior Direito":
        configurarPercursoInferiorEsquerdoInferiorDireito();
        break;
      case "Superior Esquerdo / Inferior Direito":
        configurarPercursoSuperiorEsquerdoInferiorDireito();
        break;
      case "Inferior Esquerdo / Superior Direito":
        configurarPercursoInferiorEsquerdoSuperiorDireito();
        break;
      default:
        System.out.println("Posicao desconhecida: " + posicaoInicial);
        break;
    }

    // Reinicia os indices e tempos iniciais
    indiceTrem1 = 0;
    indiceTrem2 = 0;
    tempoInicialTrem1 = 0;
    tempoInicialTrem2 = 0;

    // Cria a animacao do Trem 1
    timerTrem1 = new AnimationTimer() {
      @Override
      public void handle(long now) {
        if (tempoInicialTrem1 == 0) {
          tempoInicialTrem1 = now;
        }

        // Calcula o tempo decorrido em segundos
        double tempoDecorrido = (now - tempoInicialTrem1) / 1_000_000_000.0;

        // Avança para o proximo ponto com base na velocidade do trem
        if (indiceTrem1 < pontosTrem1.size() - 1) {
          Point2D inicio = pontosTrem1.get(indiceTrem1);
          Point2D fim = pontosTrem1.get(indiceTrem1 + 1);

          // Calcula a fracao do percurso que ja foi concluida
          double progresso = tempoDecorrido * velocidadeTrem1;
          if (progresso >= 1.0) {
            progresso = 1.0;
            indiceTrem1++;
            tempoInicialTrem1 = now;
          }

          // alterna a posicoo e a rotacao
          double x = inicio.getX() + (fim.getX() - inicio.getX()) * progresso;
          double y = inicio.getY() + (fim.getY() - inicio.getY()) * progresso;
          double rotacao = rotacoesTrem1.get(indiceTrem1);

          trem1.setLayoutX(x);
          trem1.setLayoutY(y);
          trem1.setRotate(rotacao);
        } else {
          // Reinicia o percurso
          indiceTrem1 = 0;
          tempoInicialTrem1 = now;
        }
      }
    };

    // Cria a animacao do Trem 2
    timerTrem2 = new AnimationTimer() {
      @Override
      public void handle(long now) {
        if (tempoInicialTrem2 == 0) {
          tempoInicialTrem2 = now;
        }

        // Calcula o tempo decorrido em segundos
        double tempoDecorrido = (now - tempoInicialTrem2) / 1_000_000_000.0;

        // Avança para o proximo ponto com base na velocidade
        if (indiceTrem2 < pontosTrem2.size() - 1) {
          Point2D inicio = pontosTrem2.get(indiceTrem2);
          Point2D fim = pontosTrem2.get(indiceTrem2 + 1);

          // Calcula a fracao do percurso que ja foi concluida
          double progresso = tempoDecorrido * velocidadeTrem2;
          if (progresso >= 1.0) {
            progresso = 1.0;
            indiceTrem2++;
            tempoInicialTrem2 = now;
          }

          // Interpola a posicao e a rotacao
          double x = inicio.getX() + (fim.getX() - inicio.getX()) * progresso;
          double y = inicio.getY() + (fim.getY() - inicio.getY()) * progresso;
          double rotacao = rotacoesTrem2.get(indiceTrem2);

          trem2.setLayoutX(x);
          trem2.setLayoutY(y);
          trem2.setRotate(rotacao);
        } else {
          // Reinicia o percurso
          indiceTrem2 = 0;
          tempoInicialTrem2 = now;
        }
      }
    };

    // Inicia as animacoes dos trens
    timerTrem1.start();
    timerTrem2.start();
  }

  /*
   * ***************************************************************
   * Metodo: setVelocidadeTrem1
   * Funcao: define a velocidade do trem com base no valor fornecido
   * Parametros: double velocidade, que e a velocidade do trem
   * Retorno: void
   */
  public void setVelocidadeTrem1(double velocidade) {
    this.velocidadeTrem1 = velocidade / 50.0; // Ajusta a velocidade com base no valor do slider
  }

  /*
   * ***************************************************************
   * Metodo: setVelocidadeTrem1
   * Funcao: define a velocidade do trem com base no valor fornecido
   * Parametros: double velocidade, que e a velocidade do trem
   * Retorno: void
   */
  public void setVelocidadeTrem2(double velocidade) {
    this.velocidadeTrem2 = velocidade / 50.0; // Ajusta a velocidade com base no valor do slider
  }

  /*
   * ***************************************************************
   * Metodo: resetarAnimacoes
   * Funcao:reinicia as animacoes dos trens sem mudar a posicao que eles estao
   * Parametros: nenhum
   * Retorno: void
   */
  public void resetarAnimacoes() {
    if (timerTrem1 != null && timerTrem2 != null) {
      // Para as animacoes que estao acontecendo
      timerTrem1.stop();
      timerTrem2.stop();

      // Reinicia as animacoes
      configurarAnimacoes(this.posicaoAtual);
    }
  }

  /*
   * ***************************************************************
   * Metodo: configurarPercursoSuperiorEsquerdoSuperiorDireito
   * Funcao: configura o percurso dos trens quando o trem azul esta na posicao
   * superior do lado esquerdo
   * e o trem roxo esta na posicao superior do lado direito
   * Parametros:nenhum
   * Retorno: void
   */

  private void configurarPercursoSuperiorEsquerdoSuperiorDireito() {
    // Percurso do Trem 1 Azul (Superior Esquerdo)
    pontosTrem1.add(new Point2D(368, -90)); // Ponto inicial
    pontosTrem1.add(new Point2D(362, 2));
    pontosTrem1.add(new Point2D(375, 67));
    pontosTrem1.add(new Point2D(404, 129));
    pontosTrem1.add(new Point2D(386, 197));
    pontosTrem1.add(new Point2D(363, 281));
    pontosTrem1.add(new Point2D(371, 350));
    pontosTrem1.add(new Point2D(402, 424));
    pontosTrem1.add(new Point2D(386, 480));
    pontosTrem1.add(new Point2D(361, 560));// ponto intermediario;
    pontosTrem1.add(new Point2D(361, 685)); // Ponto final

    rotacoesTrem1.add(178.8); // Rotacao inicial
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(135.0);
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(-135.0);
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(135.0);
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(-135.0);
    rotacoesTrem1.add(178.8); // Rotacao intermediaria
    rotacoesTrem1.add(178.8); // Rotacao final

    // Percurso do Trem 2 Roxo (Superior Direito)
    pontosTrem2.add(new Point2D(442, -90)); // Ponto inicial
    pontosTrem2.add(new Point2D(445, 2));
    pontosTrem2.add(new Point2D(440, 67));
    pontosTrem2.add(new Point2D(404, 129));
    pontosTrem2.add(new Point2D(441, 197));
    pontosTrem2.add(new Point2D(440, 281));
    pontosTrem2.add(new Point2D(428, 350));
    pontosTrem2.add(new Point2D(402, 424));
    pontosTrem2.add(new Point2D(418, 480));
    pontosTrem2.add(new Point2D(442, 560)); // Ponto intermediario (vertical)
    pontosTrem2.add(new Point2D(442, 685)); // Ponto final

    rotacoesTrem2.add(178.8); // Rotacao inicial
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(-135.0);
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(135.0);
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(-135.0);
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(135.0);
    rotacoesTrem2.add(178.8); // Rotacao intermediaria
    rotacoesTrem2.add(178.8); // Rotacaoo final
  }

  /*
   * ***************************************************************
   * Metodo: configurarPercursoInferiorEsquerdoInferiorDireito
   * Funcao: configura o percurso dos trens quando o trem azul esta na posicao
   * inferior do lado esquerdo
   * e o trem roxo esta na posicao inferior do lado direito
   * Parametros:nenhum
   * Retorno: void
   */
  private void configurarPercursoInferiorEsquerdoInferiorDireito() {
    // Percurso do Trem 1 Azul (Inferior Esquerdo)
    pontosTrem1.add(new Point2D(361, 685)); // Ponto inicial
    pontosTrem1.add(new Point2D(362, 562));
    pontosTrem1.add(new Point2D(375, 501));
    pontosTrem1.add(new Point2D(402, 424));
    pontosTrem1.add(new Point2D(371, 350));
    pontosTrem1.add(new Point2D(363, 281));
    pontosTrem1.add(new Point2D(386, 210));
    pontosTrem1.add(new Point2D(404, 122));
    pontosTrem1.add(new Point2D(377, 80));
    pontosTrem1.add(new Point2D(368, 50)); // Ponto intermediario (vertical)
    pontosTrem1.add(new Point2D(368, -90)); // Ponto final

    rotacoesTrem1.add(0.0); // Rotacao inicial
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(45.0);
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(-45.0);
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(45.0);
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(-45.0);
    rotacoesTrem1.add(0.0); // Rotacao intermediaria
    rotacoesTrem1.add(0.0); // Rotacao final

    // Percurso do Trem 2 roxo (Inferior Direito)
    pontosTrem2.add(new Point2D(442, 685)); // Ponto inicial
    pontosTrem2.add(new Point2D(445, 562));
    pontosTrem2.add(new Point2D(440, 501));
    pontosTrem2.add(new Point2D(402, 424));
    pontosTrem2.add(new Point2D(449, 350));
    pontosTrem2.add(new Point2D(441, 281));
    pontosTrem2.add(new Point2D(428, 210));
    pontosTrem2.add(new Point2D(404, 122));
    pontosTrem2.add(new Point2D(418, 80));
    pontosTrem2.add(new Point2D(442, 50)); // Ponto intermediario (vertical)
    pontosTrem2.add(new Point2D(442, -90)); // Ponto final

    rotacoesTrem2.add(0.0); // Rotacao inicial
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(-45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(-45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(0.0); // Rotacao final
  }

  /*
   * ***************************************************************
   * Metodo: configurarPercursoSuperiorEsquerdoInferiorDireito
   * Funcao: configura o percurso dos trens quando o trem azul esta na posicao
   * superior do lado esquerdo
   * e o trem roxo esta na posicao inferior do lado direito
   * Parametros:nenhum
   * Retorno: void
   * ****************************************************************
   */

  private void configurarPercursoSuperiorEsquerdoInferiorDireito() {
    // Percurso do Trem 1 Azul(Superior Esquerdo)
    pontosTrem1.add(new Point2D(368, -90)); // Ponto inicial
    pontosTrem1.add(new Point2D(362, 2));
    pontosTrem1.add(new Point2D(375, 67));
    pontosTrem1.add(new Point2D(404, 129));
    pontosTrem1.add(new Point2D(386, 197));
    pontosTrem1.add(new Point2D(363, 281));
    pontosTrem1.add(new Point2D(371, 350));
    pontosTrem1.add(new Point2D(402, 424));
    pontosTrem1.add(new Point2D(386, 480));
    pontosTrem1.add(new Point2D(361, 560)); // Ponto intermediario (vertical)
    pontosTrem1.add(new Point2D(361, 685)); // Ponto final

    rotacoesTrem1.add(178.8); // Rotacao inicial
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(135.0);
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(-135.0);
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(135.0);
    rotacoesTrem1.add(178.8);
    rotacoesTrem1.add(-135.0);
    rotacoesTrem1.add(178.8); // Rotacao intermediaria (vertical)
    rotacoesTrem1.add(178.8); // Rotacao final

    // Percurso do Trem 2 Roxo(Inferior Direito)
    pontosTrem2.add(new Point2D(442, 685)); // Ponto inicial
    pontosTrem2.add(new Point2D(445, 562));
    pontosTrem2.add(new Point2D(440, 501));
    pontosTrem2.add(new Point2D(402, 424));
    pontosTrem2.add(new Point2D(449, 350));
    pontosTrem2.add(new Point2D(441, 281));
    pontosTrem2.add(new Point2D(428, 210));
    pontosTrem2.add(new Point2D(404, 122));
    pontosTrem2.add(new Point2D(418, 80));
    pontosTrem2.add(new Point2D(442, 50)); // Ponto intermediario (vertical)
    pontosTrem2.add(new Point2D(442, -90)); // Ponto final

    rotacoesTrem2.add(0.0); // Rotacao inicial
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(-45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(-45.0);
    rotacoesTrem2.add(0.0);
    rotacoesTrem2.add(45.0);
    rotacoesTrem2.add(0.0);// rotacao intermediaria
    rotacoesTrem2.add(0.0); // Rotacao final
  }

  /*
   * ***************************************************************
   * Metodo: configurarPercursoInferiorEsquerdoSuperiorDireito
   * Funcao: configura o percurso dos trens quando o trem azul esta na posicao
   * inferior do lado esquerdo
   * e o trem roxo esta na posicao superior do lado direito
   * Parametros:nenhum
   * Retorno: void
   * *****************************************************************
   */

  private void configurarPercursoInferiorEsquerdoSuperiorDireito() {
    // Percurso do Trem 1 azul (Inferior Esquerdo)
    pontosTrem1.add(new Point2D(361, 685)); // Ponto inicial
    pontosTrem1.add(new Point2D(362, 562));
    pontosTrem1.add(new Point2D(375, 501));
    pontosTrem1.add(new Point2D(402, 424));
    pontosTrem1.add(new Point2D(371, 350));
    pontosTrem1.add(new Point2D(363, 281));
    pontosTrem1.add(new Point2D(386, 210));
    pontosTrem1.add(new Point2D(404, 122));
    pontosTrem1.add(new Point2D(377, 80));
    pontosTrem1.add(new Point2D(368, 50)); // Ponto intermediario (vertical)
    pontosTrem1.add(new Point2D(368, -90)); // Ponto final

    rotacoesTrem1.add(0.0); // Rotacao inicial
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(45.0);
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(-45.0);
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(45.0);
    rotacoesTrem1.add(0.0);
    rotacoesTrem1.add(-45.0);
    rotacoesTrem1.add(0.0); // Rotacao intermediaria
    rotacoesTrem1.add(0.0); // Rotaca final

    // Percurso do Trem 2 roxo(Superior Direito)
    pontosTrem2.add(new Point2D(442, -90)); // Ponto inicial
    pontosTrem2.add(new Point2D(445, 2));
    pontosTrem2.add(new Point2D(440, 67));
    pontosTrem2.add(new Point2D(404, 129));
    pontosTrem2.add(new Point2D(441, 197));
    pontosTrem2.add(new Point2D(440, 281));
    pontosTrem2.add(new Point2D(428, 350));
    pontosTrem2.add(new Point2D(402, 424));
    pontosTrem2.add(new Point2D(418, 480));
    pontosTrem2.add(new Point2D(442, 560)); // Ponto intermediario
    pontosTrem2.add(new Point2D(442, 685)); // Ponto final

    rotacoesTrem2.add(178.8); // Rotacao inicial
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(-135.0);
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(135.0);
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(-135.0);
    rotacoesTrem2.add(178.8);
    rotacoesTrem2.add(135.0);
    rotacoesTrem2.add(178.8);// ponto intermediario
    rotacoesTrem2.add(178.8); // Rotacao final
  }

} // fim da classe