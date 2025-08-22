package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.Application;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.io.IOException;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PagesController {
    private static final PagesController INSTANCE = new PagesController();
    private Button selectedButton;
    private String buttonStyle;

    public static PagesController getInstance() { return INSTANCE; }

    public void setHandleButtonBarClick(ButtonBar buttonBar) {
        ObservableList<Node> buttons = buttonBar.getButtons();
        buttons.forEach(button -> button.setOnMouseClicked(this::handleButtonBarClick));
        selectedButton = (Button) buttons.getLast();
        buttonStyle = selectedButton.getStyle();
    }

    private void handleButtonBarClick(MouseEvent event) {
        selectedButton.setStyle(buttonStyle);
        selectedButton = (Button) event.getSource();
        selectedButton.setStyle(buttonStyle + "-fx-underline: true;");
    }

    public void goToPage(String fxmlFile, VBox mainVBox) {
        VBox vBox;
        try {
            vBox = FXMLLoader.load(Application.class.getResource(fxmlFile));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        mainVBox.getChildren().clear();
        mainVBox.getChildren().addAll(vBox.getChildren());
    }

    public void logout(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Application.class.getResource("login.fxml"));

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

            stage.setOnCloseRequest(_ -> System.exit(0));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
