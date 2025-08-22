package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.model.ParkingLotView;
import com.example.productlayoutmanagement_client.model.ShelfView;
import com.example.productlayoutmanagement_client.model.Type;
import com.example.productlayoutmanagement_client.service.ShelfService;
import com.example.productlayoutmanagement_client.service.StoreService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class SchemeController implements Initializable {
    private final ShelfService shelfService = ShelfService.getInstance();
    private final StoreService storeService = StoreService.getInstance();
    private List<ShelfView> shelfViews, updatedShelfViews, removedShelfViews;
    private List<ParkingLotView> parkingLotViews;
    private ShelfView selectedShelfView;
    private ParkingLotView selectedParkingLotView;
    @FXML
    private Pane pane;
    @FXML
    private TextField productNameField;
    @FXML
    private Spinner<Double> xSpinner, ySpinner, lengthSpinner, widthSpinner;
    @FXML
    private RadioButton storeRadioBtn, stockRadioBtn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        updatedShelfViews = new ArrayList<>();
        removedShelfViews = new ArrayList<>();
        xSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(1, 2000, 1));
        ySpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(1, 2000, 1));
        lengthSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(10, 2000, 10));
        widthSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(10, 2000, 10));

        try {
            shelfViews = shelfService.getShelfViews();
            parkingLotViews = storeService.getStore().getParkingLots()
                    .stream()
                    .map(parkingLot -> new ParkingLotView(
                            parkingLot.getX(),
                            parkingLot.getY()
                    ))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        shelfViews.stream().map(ShelfView::getRectangle).forEach(this::addRectangle);
        parkingLotViews.stream().map(ParkingLotView::getRectangle).forEach(this::addRectangle);
    }

    private void addRectangle(Rectangle rectangle) {
        rectangle.setOnMouseClicked(this::handleRectangleClick);
        pane.getChildren().add(rectangle);
    }

    private void handleRectangleClick(MouseEvent event) {
        if(selectedShelfView != null)
            selectedShelfView.getRectangle().setStroke(Color.BLACK);
        else if(selectedParkingLotView != null)
            selectedParkingLotView.getRectangle().setStroke(Color.BLACK);
        Rectangle selectedRectangle = (Rectangle) event.getSource();

        if(selectedRectangle.getFill() == Color.WHITE) {
            selectedShelfView = null;
            selectedParkingLotView = parkingLotViews.stream()
                    .filter(parkingLotView -> parkingLotView.getRectangle() == selectedRectangle)
                    .findFirst().get();
        } else {
            selectedParkingLotView = null;
            selectedShelfView = shelfViews.stream()
                    .filter(shelfView -> shelfView.getRectangle() == selectedRectangle)
                    .findFirst().get();

            productNameField.setText(selectedShelfView.getProductName());
            if(selectedShelfView.getType() == Type.STORE) storeRadioBtn.setSelected(true);
            else stockRadioBtn.setSelected(true);
        }

        xSpinner.getValueFactory().setValue(selectedRectangle.getX());
        ySpinner.getValueFactory().setValue(selectedRectangle.getY());
        lengthSpinner.getValueFactory().setValue(selectedRectangle.getHeight());
        widthSpinner.getValueFactory().setValue(selectedRectangle.getWidth());

        selectedRectangle.setStroke(Color.DEEPSKYBLUE);
    }

    public void addShelfView(ActionEvent event) {
        if(!productNameField.getText().isEmpty()) {
            ShelfView shelfView = createShelfViewFromForm();
            if(isCorrectShelfViewToAdd(shelfView)) {
                shelfViews.add(shelfView);
                addRectangle(shelfView.getRectangle());
            }
        }
    }

    private ShelfView createShelfViewFromForm() {
        return new ShelfView(
                null,
                xSpinner.getValue(),
                ySpinner.getValue(),
                lengthSpinner.getValue(),
                widthSpinner.getValue(),
                storeRadioBtn.isSelected() ? Type.STORE : Type.STOCK,
                productNameField.getText());
    }

    private boolean isCorrectShelfViewToAdd(ShelfView shelfView) {
        for(ShelfView view : shelfViews) {
            if(shelfView.getProductName().equals(view.getProductName())
                    && shelfView.getType().equals(view.getType())) {
                showAlert("Уже существует элемент с такими товаром и типом");
                return false;
            }
        }

        return isCorrectRectangleToAdd(shelfView.getRectangle()) && isWithinBounds(shelfView.getRectangle());
    }

    private boolean isCorrectRectangleToAdd(Rectangle rectangle) {
        for(ShelfView view : shelfViews) {
            if(rectangle.getBoundsInParent().intersects(view.getRectangle().getBoundsInParent())) {
                showAlert("Элементы пересекаются");
                return false;
            }
        }
        for(ParkingLotView view : parkingLotViews) {
            if(rectangle.getBoundsInParent().intersects(view.getRectangle().getBoundsInParent())) {
                showAlert("Элементы пересекаются");
                return false;
            }
        }

        return isWithinBounds(rectangle);
    }

    private boolean isWithinBounds(Rectangle rectangle) {
        return rectangle.getX() >= 0 && rectangle.getX() + rectangle.getWidth() <= pane.getWidth()
                && rectangle.getY() >= 0 && rectangle.getY() + rectangle.getHeight() <= pane.getHeight();
    }

    private void showAlert(String contentText) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(contentText);
        alert.showAndWait();
    }

    public void addParkingLotView(ActionEvent event) {
        ParkingLotView parkingLotView = new ParkingLotView(xSpinner.getValue(), ySpinner.getValue());
        if(isCorrectRectangleToAdd(parkingLotView.getRectangle())) {
            parkingLotViews.add(parkingLotView);
            addRectangle(parkingLotView.getRectangle());
        }
    }

    public void updateElement(ActionEvent event) {
        if(selectedShelfView != null && !productNameField.getText().isEmpty()) {
            ShelfView updatedShelfView = createShelfViewFromForm();
            updatedShelfView.setId(selectedShelfView.getId());

            if(isCorrectShelfViewToUpdate(updatedShelfView, selectedShelfView)) {
                selectedShelfView.setProductName(productNameField.getText());
                selectedShelfView.setType(storeRadioBtn.isSelected() ? Type.STORE : Type.STOCK);
                selectedShelfView.getRectangle().setX(xSpinner.getValue());
                selectedShelfView.getRectangle().setY(ySpinner.getValue());
                selectedShelfView.getRectangle().setHeight(lengthSpinner.getValue());
                selectedShelfView.getRectangle().setWidth(widthSpinner.getValue());
                selectedShelfView.setUpdated(true);
                if(selectedShelfView.getType().equals(Type.STORE)) {
                    selectedShelfView.setType(Type.STORE);
                    selectedShelfView.getRectangle().setFill(Color.LIGHTGRAY);
                } else {
                    selectedShelfView.setType(Type.STOCK);
                    selectedShelfView.getRectangle().setFill(Color.LIGHTSLATEGRAY);
                }
            }
        }
        else if(selectedParkingLotView != null) {
            ParkingLotView updatedParkingLotView = new ParkingLotView(xSpinner.getValue(), ySpinner.getValue());
            if(isCorrectRectangleToUpdate(updatedParkingLotView.getRectangle(), selectedParkingLotView.getRectangle())) {
                selectedParkingLotView.getRectangle().setX(xSpinner.getValue());
                selectedParkingLotView.getRectangle().setY(ySpinner.getValue());
            }
        }
    }

    private boolean isCorrectShelfViewToUpdate(ShelfView shelfView, ShelfView oldShelfView) {
        for(ShelfView view : shelfViews) {
            if(shelfView.getProductName().equals(view.getProductName())
                    && shelfView.getType().equals(view.getType())
                    && !oldShelfView.equals(view)) {
                showAlert("Уже существует элемент с такими товаром и типом");
                return false;
            }
        }

        return isCorrectRectangleToUpdate(shelfView.getRectangle(), oldShelfView.getRectangle())
                && isWithinBounds(shelfView.getRectangle());
    }

    private boolean isCorrectRectangleToUpdate(Rectangle rectangle, Rectangle oldRectangle) {
        for(ShelfView view : shelfViews) {
            if(rectangle.getBoundsInParent().intersects(view.getRectangle().getBoundsInParent())
                    && !oldRectangle.equals(view.getRectangle())) {
                showAlert("Элементы пересекаются");
                return false;
            }
        }
        for(ParkingLotView view : parkingLotViews) {
            if(rectangle.getBoundsInParent().intersects(view.getRectangle().getBoundsInParent())
                    && !oldRectangle.equals(view.getRectangle())) {
                showAlert("Элементы пересекаются");
                return false;
            }
        }

        return isWithinBounds(rectangle);
    }

    public void removeElement(ActionEvent event) {
        if(selectedShelfView != null) {
            pane.getChildren().remove(selectedShelfView.getRectangle());
            shelfViews.remove(selectedShelfView);
            if(selectedShelfView.getId() != null) removedShelfViews.add(selectedShelfView);
            selectedShelfView = null;
        }
        else if(selectedParkingLotView != null) {
            pane.getChildren().remove(selectedParkingLotView.getRectangle());
            parkingLotViews.remove(selectedParkingLotView);
            selectedParkingLotView = null;
        }
    }

    public void saveScheme(ActionEvent event) throws Exception {
        updatedShelfViews = shelfViews.stream()
                .filter(shelfView -> shelfView.getId() == null || shelfView.isUpdated())
                .collect(Collectors.toList());
        shelfService.updateShelves(shelfViews);
        if(!removedShelfViews.isEmpty()) shelfService.removeShelves(removedShelfViews);
        storeService.updateParkingLots(parkingLotViews);
    }
}
