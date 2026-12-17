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
        telaPrincipal.fitWidthProperty().bind(root.widthProperty());
        telaPrincipal.fitHeightProperty().bind(root.heightProperty());
    }

    @FXML
    private void abrirSecondary(ActionEvent event) throws IOException {

       App.setRoot("secondary");
    }
}