package com.example.productlayoutmanagement_client.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ButtonBar;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminController implements Initializable {
    private final PagesController pagesController = PagesController.getInstance();
    @FXML
    private VBox mainVBox;
    @FXML
    private ButtonBar buttonBar;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pagesController.setHandleButtonBarClick(buttonBar);
        pagesController.goToPage("managementForAdmin.fxml", mainVBox);
    }

    public void goToManagement(ActionEvent event) {
        pagesController.goToPage("managementForAdmin.fxml", mainVBox);
    }

    public void goToScheme(ActionEvent event) {
        pagesController.goToPage("scheme.fxml", mainVBox);
    }

    public void goToPathScheme(ActionEvent event) {
        pagesController.goToPage("pathScheme.fxml", mainVBox);
    }

    public void goToSettings(ActionEvent event) {
        pagesController.goToPage("settings.fxml", mainVBox);
    }

    public void goToNotifications(ActionEvent event) {
        pagesController.goToPage("notifications.fxml", mainVBox);
    }

    public void logout(ActionEvent event) {
        pagesController.logout(event);
    }
}
