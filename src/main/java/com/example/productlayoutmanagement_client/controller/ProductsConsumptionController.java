package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.dto.ProductConsumptionDto;
import com.example.productlayoutmanagement_client.service.ProductConsumptionService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.LongStringConverter;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class ProductsConsumptionController implements Initializable {
    private final ProductConsumptionService productConsumptionService = ProductConsumptionService.getInstance();
    @FXML
    private TableView<ProductConsumptionDto> productsTable;
    @FXML
    private DatePicker startDatePicker, endDatePicker;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        productsTable.setPlaceholder(new Label(""));

        TableColumn<ProductConsumptionDto, String> nameColumn = new TableColumn<>("Товар");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        nameColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        TableColumn<ProductConsumptionDto, Long> quantityColumn = new TableColumn<>("Количество");
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        quantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new LongStringConverter()));

        productsTable.getColumns().addAll(nameColumn, quantityColumn);
    }

    public void generateReport(ActionEvent event) {
        try {
            productsTable.getItems().clear();
            LocalDate startDate = startDatePicker.getValue();
            LocalDate endDate = endDatePicker.getValue();

            if(startDate != null && endDate != null && !startDate.isAfter(endDate)) {
                List<ProductConsumptionDto> productsConsumption =
                        productConsumptionService.getProductsConsumption(startDate, endDate);
                productsTable.getItems().addAll(productsConsumption);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
