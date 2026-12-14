package com.mycompany.joguinho;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML

    private StackPane root;

    @FXML
    private ImageView telaPrincipal;

    @FXML
    public void initialize() {

        // Faz o fundo acompanhar o tamanho da janela
        telaPrincipal.fitWidthProperty()
                .bind(root.widthProperty());

        telaPrincipal.fitHeightProperty()
                .bind(root.heightProperty());
    }

    @FXML
    private void abrirSecondary(ActionEvent event) throws IOException {

        Parent tela = FXMLLoader.load(
            getClass().getResource(
                "/com/mycompany/joguinho/secondary.fxml"
            )
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(tela));
        stage.show();
    private void switchToSecondary() throws IOException {
       
    }
}
