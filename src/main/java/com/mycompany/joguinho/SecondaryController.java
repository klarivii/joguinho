package com.mycompany.joguinho;

import java.io.IOException;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class SecondaryController {

    @FXML
    private StackPane root;

    @FXML
    private ImageView menu;

    @FXML
    private ToggleButton paciente1;

    @FXML
    private ToggleButton paciente2;

    @FXML
    private ToggleButton paciente3;

    @FXML
    private ToggleButton paciente4;

    @FXML
    private ToggleButton paciente5;

    // Medidas (em pixels) dos quadrados dentro da imagem menuSelect.jpg original (1408 x 732)
    private static final double IMAGEM_LARGURA = 1408;
    private static final double IMAGEM_ALTURA = 732;
    private static final double CARTAO_LARGURA = 188;
    private static final double CARTAO_ALTURA = 144;
    private static final double CARTAO_Y = 315;
    private static final double[] CARTOES_X = {202, 409, 616, 823, 1030};

    @FXML
    public void initialize() {

        menu.fitWidthProperty().bind(root.widthProperty());
        menu.fitHeightProperty().bind(root.heightProperty());

        paciente1.setUserData("dog");
        paciente2.setUserData("gato");
        paciente3.setUserData("coala");
        paciente4.setUserData("raposa");
        paciente5.setUserData("tartaruga");

        // 1. Atualiza as imagens dos cartões (triste se doente, feliz se curado)
        atualizarCartoesPacientes();

        // 2. Se todos os 5 já estiverem curados, vai direto para a Tela Final
        if (Paciente.todosCurados()) {
            Platform.runLater(this::abrirTelaFinal);
            return;
        }

        // Reposiciona os botões sempre que a janela mudar de tamanho
        root.widthProperty().addListener((obs, antigo, novo) -> posicionarCartoes());
        root.heightProperty().addListener((obs, antigo, novo) -> posicionarCartoes());
        posicionarCartoes();
    }

    // Troca a imagem dentro do ToggleButton conforme o estado de cura do paciente
    private void atualizarCartoesPacientes() {
        atualizarImagemBotao(paciente1, Paciente.cachorroCurado ? "dogCurado.png" : "dogDoente.png");
        atualizarImagemBotao(paciente2, Paciente.gatoCurado ? "gatoCurado.png" : "gatoDoente.png");
        atualizarImagemBotao(paciente3, Paciente.coalaCurado ? "coalaCurado.png" : "coalaDoente.png");
        atualizarImagemBotao(paciente4, Paciente.raposaCurada ? "raposaCurada.png" : "raposaDoente.png");
        atualizarImagemBotao(paciente5, Paciente.tartarugaCurada ? "tartarugaCurada.png" : "tartarugaDoente.png");
    }

    private void atualizarImagemBotao(ToggleButton botao, String nomeArquivo) {
        if (botao != null && botao.getGraphic() instanceof ImageView) {
            ImageView desenho = (ImageView) botao.getGraphic();
            desenho.setImage(new Image(getClass().getResourceAsStream("/com/mycompany/joguinho/" + nomeArquivo)));
        }
    }

    // Carrega a tela final de vitória com créditos e botão "Jogar Novamente"
    private void abrirTelaFinal() {
        try {
            Parent tela = FXMLLoader.load(
                getClass().getResource("/com/mycompany/joguinho/telaFinal.fxml")
            );
            Stage stage = (Stage) root.getScene().getWindow();
            stage.setScene(new Scene(tela));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Coloca cada botão exatamente sobre o quadrado correspondente do fundo
    private void posicionarCartoes() {

        double largura = root.getWidth();
        double altura = root.getHeight();

        if (largura <= 0 || altura <= 0) {
            return;
        }

        double escalaX = largura / IMAGEM_LARGURA;
        double escalaY = altura / IMAGEM_ALTURA;

        ToggleButton[] botoes = {paciente1, paciente2, paciente3, paciente4, paciente5};

        double w = CARTAO_LARGURA * escalaX;
        double h = CARTAO_ALTURA * escalaY;

        for (int i = 0; i < botoes.length; i++) {

            ToggleButton botao = botoes[i];

            botao.setLayoutX(CARTOES_X[i] * escalaX);
            botao.setLayoutY(CARTAO_Y * escalaY);

            botao.setMinSize(w, h);
            botao.setPrefSize(w, h);
            botao.setMaxSize(w, h);

            // O desenho do bichinho ocupa quase todo o quadrado, com uma pequena margem
            ImageView desenho = (ImageView) botao.getGraphic();
            desenho.setFitWidth(w * 0.9);
            desenho.setFitHeight(h * 0.92);
        }
    }

    @FXML
    private void selecionarPaciente(ActionEvent event)
            throws IOException {

        ToggleButton selecionado =
                (ToggleButton) event.getSource();

        String paciente = selecionado.getUserData().toString();

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource(
                "/com/mycompany/joguinho/consultorio.fxml"
            )
        );

        Parent tela = loader.load();

        ConsultorioController controller = loader.getController();

        controller.setPaciente(paciente);

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(tela));
        stage.show();
    }

    @FXML
    private void voltarPrimary(ActionEvent event)
            throws IOException {

        App.setRoot("primary");
    }
}