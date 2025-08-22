package com.example.productlayoutmanagement_client.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ButtonBar;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class OperatorController implements Initializable {
    private final PagesController pagesController = PagesController.getInstance();
    @FXML
    private VBox mainVBox;
    @FXML
    private ButtonBar buttonBar;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pagesController.setHandleButtonBarClick(buttonBar);
        pagesController.goToPage("managementForOperator.fxml", mainVBox);
    }

    public void goToManagement(ActionEvent event) {
        pagesController.goToPage("managementForOperator.fxml", mainVBox);
    }

    public void goToProductsRemnants(ActionEvent event) {
        pagesController.goToPage("productsRemnants.fxml", mainVBox);
    }

    public void goToProductsConsumption(ActionEvent event) {
        pagesController.goToPage("productsConsumption.fxml", mainVBox);
    }

    public void logout(ActionEvent event) {
        pagesController.logout(event);
    }
}
