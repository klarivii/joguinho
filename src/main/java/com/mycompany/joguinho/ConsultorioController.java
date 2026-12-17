package com.mycompany.joguinho;

import java.io.IOException;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ConsultorioController {

    @FXML
    private ImageView fundo;

    @FXML
    private ImageView animal;

    @FXML
    private Label problema;

    @FXML
    private ImageView atadura;

    @FXML
    private ImageView bandaid;

    @FXML
    private ImageView spray;

    @FXML
    private ImageView xarope;

    private String pacienteAtual;

    private int etapaGato = 0;

    private boolean tratamentoConcluido = false;

    // Posições guardadas no início do arraste
    private double mouseInicialX;
    private double mouseInicialY;
    private double translateInicialX;
    private double translateInicialY;

    public void initialize() {

        fundo.setImage(carregarImagem("maca.jpg"));

        atadura.setImage(carregarImagem("atadura.png"));
        bandaid.setImage(carregarImagem("bandaid.png"));
        spray.setImage(carregarImagem("spray.png"));
        xarope.setImage(carregarImagem("xarope.png"));
    }

    private Image carregarImagem(String arquivo) {

        var url = getClass().getResource(
            "/com/mycompany/joguinho/" + arquivo
        );

        if (url == null) {
            throw new IllegalArgumentException(
                "Imagem não encontrada: " + arquivo
            );
        }

        return new Image(url.toExternalForm());
    }

    public void setPaciente(String paciente) {

        pacienteAtual = paciente;
        etapaGato = 0;
        tratamentoConcluido = false;

        String arquivo = "";
        String descricao = "";

        switch (paciente) {

            case "dog":
                arquivo = Paciente.cachorroCurado ? "dogCurado.png" : "dogDoente.png";
                descricao = Paciente.cachorroCurado
                        ? "O cachorrinho já está curado e super feliz!"
                        : "O cachorrinho brigou com o gato e está com um ferimento na orelha. Ajude-o a melhorar!";
                tratamentoConcluido = Paciente.cachorroCurado;
                break;

            case "gato":
                arquivo = Paciente.gatoCurado ? "gatoCurado.png" : "gatoDoente.png";
                descricao = Paciente.gatoCurado
                        ? "O gatinho já está livre das pulgas e curado!"
                        : "O gatinho está com carrapatos e arranhões. Ajude-o a melhorar!";
                tratamentoConcluido = Paciente.gatoCurado;
                break;

            case "coala":
                arquivo = Paciente.coalaCurado ? "coalaCurado.png" : "coalaDoente.png";
                descricao = Paciente.coalaCurado
                        ? "A febre do coalinha já passou!"
                        : "O coalinha está com febre. Ajude-o a melhorar!";
                tratamentoConcluido = Paciente.coalaCurado;
                break;

            case "raposa":
                arquivo = Paciente.raposaCurada ? "raposaCurada.png" : "raposaDoente.png";
                descricao = Paciente.raposaCurada
                        ? "A patinha da raposinha já está bem cuidada!"
                        : "A raposinha está com um ferimento na pata. Ajude-a a melhorar!";
                tratamentoConcluido = Paciente.raposaCurada;
                break;

            case "tartaruga":
                arquivo = Paciente.tartarugaCurada ? "tartarugaCurada.png" : "tartarugaDoente.png";
                descricao = Paciente.tartarugaCurada
                        ? "O casco da tartaruguinha já está protegido!"
                        : "A tartaruguinha está com o casco quebrado. Ajude-a a melhorar!";
                tratamentoConcluido = Paciente.tartarugaCurada;
                break;
        }

        animal.setImage(carregarImagem(arquivo));
        problema.setText(descricao);
    }

    // 1) Clicou no instrumento: guarda de onde o arraste começou
    @FXML
    private void iniciarArraste(MouseEvent event) {

        ImageView instrumento = (ImageView) event.getSource();

        mouseInicialX = event.getSceneX();
        mouseInicialY = event.getSceneY();
        translateInicialX = instrumento.getTranslateX();
        translateInicialY = instrumento.getTranslateY();

        // Desenha o instrumento por cima dos outros sem mudar a ordem no HBox
        instrumento.setViewOrder(-1);
        instrumento.setCursor(Cursor.CLOSED_HAND);

        event.consume();
    }

    // 2) Moveu o mouse com o botão apertado: o instrumento acompanha
    @FXML
    private void arrastarInstrumento(MouseEvent event) {

        ImageView instrumento = (ImageView) event.getSource();

        instrumento.setTranslateX(
            translateInicialX + (event.getSceneX() - mouseInicialX)
        );
        instrumento.setTranslateY(
            translateInicialY + (event.getSceneY() - mouseInicialY)
        );

        event.consume();
    }

    // 3) Soltou o botão: vê se está sobre o animal e devolve o instrumento ao lugar
    @FXML
    private void soltarInstrumento(MouseEvent event) {

        ImageView instrumento = (ImageView) event.getSource();

        // Posição do centro do instrumento e área do animal, na mesma referência (cena)
        Bounds areaInstrumento = instrumento.localToScene(instrumento.getBoundsInLocal());
        Bounds areaAnimal = animal.localToScene(animal.getBoundsInLocal());

        boolean sobreOAnimal = areaAnimal.contains(
            areaInstrumento.getCenterX(),
            areaInstrumento.getCenterY()
        );

        if (sobreOAnimal && !tratamentoConcluido) {
            verificarTratamento(instrumento.getId());
        }

        // Volta suavemente para a posição original
        TranslateTransition volta = new TranslateTransition(Duration.millis(250), instrumento);
        volta.setToX(0);
        volta.setToY(0);
        volta.setOnFinished(e -> instrumento.setViewOrder(0));
        volta.play();

        instrumento.setCursor(Cursor.HAND);

        event.consume();
    }

    private void verificarTratamento(String instrumento) {

        switch (pacienteAtual) {

            case "dog":

                if (instrumento.equals("bandaid")) {
                    curarAnimal("dogCurado.png");
                } else {
                    problema.setText("Esse não é o instrumento certo! Tente o bandaid.");
                }

                break;

            case "gato":

                if (etapaGato == 0) {

                    if (instrumento.equals("spray")) {
                        etapaGato = 1;
                        problema.setText("Muito bem! Agora use o bandaid para cuidar dos arranhões.");
                    } else {
                        problema.setText("Primeiro precisamos usar o spray!");
                    }

                } else if (etapaGato == 1) {

                    if (instrumento.equals("bandaid")) {
                        curarAnimal("gatoCurado.png");
                    } else {
                        problema.setText("Agora é a vez do bandaid!");
                    }
                }

                break;

            case "coala":

                if (instrumento.equals("xarope")) {
                    curarAnimal("coalaCurado.png");
                } else {
                    problema.setText("O coalinha precisa do xarope!");
                }

                break;

            case "raposa":

                if (instrumento.equals("atadura")) {
                    curarAnimal("raposaCurada.png");
                } else {
                    problema.setText("A raposinha precisa da atadura!");
                }

                break;

            case "tartaruga":

                if (instrumento.equals("bandaid")) {
                    curarAnimal("tartarugaCurada.png");
                } else {
                    problema.setText("A tartaruguinha precisa do bandaid!");
                }

                break;
        }
    }

    private void curarAnimal(String imagemCurada) {

        animal.setImage(carregarImagem(imagemCurada));

        tratamentoConcluido = true;

        // Salva no estado global que este paciente já foi curado
        switch (pacienteAtual) {
            case "dog":
                Paciente.cachorroCurado = true;
                break;
            case "gato":
                Paciente.gatoCurado = true;
                break;
            case "coala":
                Paciente.coalaCurado = true;
                break;
            case "raposa":
                Paciente.raposaCurada = true;
                break;
            case "tartaruga":
                Paciente.tartarugaCurada = true;
                break;
        }

        problema.setText(
            "Parabéns! Você cuidou muito bem desse bichinho! 💗"
        );

        // Aguarda 1,8s para o jogador ver o bichinho curado e avança de tela
        PauseTransition pausa = new PauseTransition(Duration.seconds(1.8));
        pausa.setOnFinished(e -> avancarAposTratamento());
        pausa.play();
    }

    private void avancarAposTratamento() {
        try {
            String proximaTela = Paciente.todosCurados()
                    ? "/com/mycompany/joguinho/telaFinal.fxml"
                    : "/com/mycompany/joguinho/secondary.fxml";

            Parent tela = FXMLLoader.load(getClass().getResource(proximaTela));
            Stage stage = (Stage) animal.getScene().getWindow();
            stage.setScene(new Scene(tela));
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}  