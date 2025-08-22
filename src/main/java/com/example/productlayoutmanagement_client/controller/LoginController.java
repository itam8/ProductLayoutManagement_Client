package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.Application;
import com.example.productlayoutmanagement_client.UserInformation;
import com.example.productlayoutmanagement_client.service.UserService;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class LoginController {
    private final UserService userService = UserService.getInstance();
    @FXML
    private TextField loginField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    public void login(ActionEvent event) {
        if (loginField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            errorLabel.setText("Все поля должны быть заполнены");
            errorLabel.setVisible(true);
        }
        else {
            try {
                userService.login(loginField.getText(), passwordField.getText());

                Parent root = FXMLLoader.load(Application.class.getResource("admin.fxml"));
                if(UserInformation.getRole().equals("ROLE_OPERATOR"))
                    root = FXMLLoader.load(Application.class.getResource("operator.fxml"));

                Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();

                stage.setOnCloseRequest(_ -> System.exit(0));
            } catch (Exception e) {
                errorLabel.setText("Неправильный логин или пароль");
                errorLabel.setVisible(true);
            }
        }
    }
}
