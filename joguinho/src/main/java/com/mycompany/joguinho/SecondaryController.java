package com.mycompany.joguinho;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ToggleButton;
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

    // Ajusta o fundo ao tamanho da tela
    @FXML
    public void initialize() {

        menu.fitWidthProperty()
                .bind(root.widthProperty());

        menu.fitHeightProperty()
                .bind(root.heightProperty());
    }

    // Seleciona o paciente
    @FXML
    private void selecionarPaciente() {

        if (paciente1.isSelected()) {

            paciente1.setStyle(
                "-fx-background-color: rgba(140,220,245,0.35);" +
                "-fx-border-color: #65c5e5;" +
                "-fx-border-width: 4;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 0;"
            );

        } else {

            paciente1.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;" +
                "-fx-padding: 0;"
            );
        }
    }

    // Volta para o menu principal
    @FXML
    private void voltarPrimary(ActionEvent event)
            throws IOException {

        Parent tela = FXMLLoader.load(
            getClass().getResource(
                "/com/mycompany/joguinho/primary.fxml"
            )
        );

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(tela));
        stage.show();
    }
}
