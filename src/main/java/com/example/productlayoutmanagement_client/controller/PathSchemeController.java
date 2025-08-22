package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.model.ParkingLotView;
import com.example.productlayoutmanagement_client.model.SchemeNode;
import com.example.productlayoutmanagement_client.model.ShelfView;
import com.example.productlayoutmanagement_client.model.Store;
import com.example.productlayoutmanagement_client.service.ShelfService;
import com.example.productlayoutmanagement_client.service.StoreService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class PathSchemeController implements Initializable {
    private final ShelfService shelfService = ShelfService.getInstance();
    private final StoreService storeService = StoreService.getInstance();
    private List<ShelfView> shelfViews;
    private List<ParkingLotView> parkingLotViews;
    private List<SchemeNode> pathScheme;
    @FXML
    private Pane pane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            shelfViews = shelfService.getShelfViews();
            Store store = storeService.getStore();
            parkingLotViews = store.getParkingLots()
                    .stream()
                    .map(parkingLot -> new ParkingLotView(
                            parkingLot.getX(),
                            parkingLot.getY()
                    ))
                    .collect(Collectors.toList());
            pathScheme = store.getPathScheme();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        addViewsToPane();
    }

    private void addViewsToPane() {
        shelfViews.stream().map(ShelfView::getRectangle).forEach(pane.getChildren()::add);
        parkingLotViews.stream().map(ParkingLotView::getRectangle).forEach(pane.getChildren()::add);
        pathScheme.forEach(schemeNode -> {
            Double startX = schemeNode.getX();
            Double startY = schemeNode.getY();
            pane.getChildren().add(new Circle(startX, startY, 5));

            schemeNode.getNeighborIndexes().forEach(index -> pane.getChildren().add(new Line(
                    pathScheme.get(index).getX(),
                    pathScheme.get(index).getY(),
                    startX,
                    startY)));
        });
    }

    public void loadFile(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Загрузка JSON-файла");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON-файл", "*.json"));
        File selectedFile = fileChooser.showOpenDialog(pane.getScene().getWindow());

        try {
            ObjectMapper mapper = new ObjectMapper();
            String content = new String(Files.readAllBytes(selectedFile.toPath()));

            pathScheme = mapper.readValue(content, new TypeReference<>() {});
            pane.getChildren().clear();
            addViewsToPane();
        } catch (IOException e) {
            showAlert("Неправильная структура файла");
        }
    }

    private void showAlert(String contentText) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(contentText);
        alert.showAndWait();
    }

    public void savePathScheme(ActionEvent event) throws Exception {
        storeService.updatePathScheme(pathScheme);
    }
}
