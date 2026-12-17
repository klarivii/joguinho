package com.mycompany.joguinho;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class TelaFinalController {

    @FXML
    private StackPane root;

    @FXML
    private ImageView fundoFinal;

    @FXML
    private Button btnJogarNovamente;

    // Coordenadas exatas do botão "JOGAR NOVAMENTE" dentro de parabens2.jpeg (1280 x 720)
    private static final double IMAGEM_LARGURA = 1280;
    private static final double IMAGEM_ALTURA = 720;
    private static final double BOTAO_X = 466;
    private static final double BOTAO_Y = 623;
    private static final double BOTAO_LARGURA = 348;
    private static final double BOTAO_ALTURA = 66;

    @FXML
    public void initialize() {
        fundoFinal.fitWidthProperty().bind(root.widthProperty());
        fundoFinal.fitHeightProperty().bind(root.heightProperty());

        root.widthProperty().addListener((obs, antigo, novo) -> posicionarBotao());
        root.heightProperty().addListener((obs, antigo, novo) -> posicionarBotao());
        posicionarBotao();
    }

    private void posicionarBotao() {
        double largura = root.getWidth();
        double altura = root.getHeight();

        if (largura <= 0 || altura <= 0) {
            return;
        }

        double escalaX = largura / IMAGEM_LARGURA;
        double escalaY = altura / IMAGEM_ALTURA;

        btnJogarNovamente.setLayoutX(BOTAO_X * escalaX);
        btnJogarNovamente.setLayoutY(BOTAO_Y * escalaY);
        btnJogarNovamente.setMinSize(BOTAO_LARGURA * escalaX, BOTAO_ALTURA * escalaY);
        btnJogarNovamente.setPrefSize(BOTAO_LARGURA * escalaX, BOTAO_ALTURA * escalaY);
        btnJogarNovamente.setMaxSize(BOTAO_LARGURA * escalaX, BOTAO_ALTURA * escalaY);
    }

    @FXML
    private void jogarNovamente(ActionEvent event) throws IOException {
        // Reseta todos os 5 bichinhos para doentes novamente
        Paciente.reiniciarJogo();

        // Volta para a tela inicial do jogo
        Parent tela = FXMLLoader.load(
            getClass().getResource("/com/mycompany/joguinho/primary.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(tela));
        stage.show();
    }
}