package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.RobotSystemLoader;
import com.example.productlayoutmanagement_client.RobotsUpdater;
import com.example.productlayoutmanagement_client.dto.CommandDto;
import com.example.productlayoutmanagement_client.model.Command;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class ManagementForAdminController implements Initializable {
    private final RobotSystemLoader robotSystemLoader = RobotSystemLoader.getInstance();
    private final RobotsUpdater robotsUpdater = RobotsUpdater.getInstance();
    @FXML
    private Pane pane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        robotSystemLoader.load(pane);
    }

    public void stopRobots(ActionEvent event) {
        robotsUpdater.sendMoveCommand(new CommandDto(Command.STOP));
    }

    public void resumeRobots(ActionEvent event) {
        robotsUpdater.sendMoveCommand(new CommandDto(Command.RESUME));
    }
}
