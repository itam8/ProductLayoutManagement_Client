package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.service.NotificationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class NotificationsController implements Initializable {
    private final NotificationService notificationService = NotificationService.getInstance();
    private ObservableList<String> notifications;
    @FXML
    private ListView<String> notificationsListView;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            notifications = FXCollections.observableArrayList(
                    notificationService.getNotifications()
                            .stream()
                            .map(notificationDto ->
                                    notificationDto.getMessage() + "\t\t\t"
                                            + notificationDto.getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")))
                            .collect(Collectors.toList())
            );
            notificationsListView.setItems(notifications);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(MouseEvent event) {
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            String selectedItem = notificationsListView.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                notifications.remove(selectedItem);
            }
        }
    }
}
