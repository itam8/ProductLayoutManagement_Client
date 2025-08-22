package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.dto.ProductDto;
import com.example.productlayoutmanagement_client.service.ProductService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.ResourceBundle;

public class ProductsRemnantsController implements Initializable {
    private final ProductService productService = ProductService.getInstance();
    @FXML
    private TableView<ProductDto> productsTable;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        productsTable.setPlaceholder(new Label(""));

        TableColumn<ProductDto, String> nameColumn = new TableColumn<>("Товар");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        TableColumn<ProductDto, Integer> storeQuantityColumn = new TableColumn<>("Количество в магазине");
        storeQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("storeQuantity"));
        storeQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));

        TableColumn<ProductDto, Integer> stockQuantityColumn = new TableColumn<>("Количество на складе");
        stockQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));
        stockQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));

        productsTable.getColumns().addAll(nameColumn, storeQuantityColumn, stockQuantityColumn);
    }

    public void generateReport(ActionEvent event) {
        try {
            productsTable.getItems().clear();
            productsTable.getItems().addAll(productService.getProducts());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
