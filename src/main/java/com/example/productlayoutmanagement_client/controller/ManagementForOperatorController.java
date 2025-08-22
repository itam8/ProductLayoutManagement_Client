package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.RobotSystemLoader;
import com.example.productlayoutmanagement_client.RobotsUpdater;
import com.example.productlayoutmanagement_client.dto.CommandDto;
import com.example.productlayoutmanagement_client.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class ManagementForOperatorController implements Initializable {
    private final RobotSystemLoader robotSystemLoader = RobotSystemLoader.getInstance();
    private final RobotsUpdater robotsUpdater = RobotsUpdater.getInstance();
    @FXML
    private Pane pane;
    @FXML
    private TextField productNameField;
    @FXML
    private Spinner<Integer> containersCountSpinner;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        containersCountSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));

        robotSystemLoader.load(pane);
    }

    public void moveProductsToStore(ActionEvent event) {
        moveProducts(Command.MOVE_TO_STORE);
    }

    public void moveProducts(Command command) {
        String productName = productNameField.getText();
        if(!productName.isEmpty())
            robotsUpdater.sendMoveCommand(new CommandDto(productName, containersCountSpinner.getValue(), command));
    }

    public void moveProductsToStock(ActionEvent event) {
        moveProducts(Command.MOVE_TO_STOCK);
    }
}
