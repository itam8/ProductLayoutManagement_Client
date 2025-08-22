package com.example.productlayoutmanagement_client.controller;

import com.example.productlayoutmanagement_client.dto.ProductDto;
import com.example.productlayoutmanagement_client.model.Store;
import com.example.productlayoutmanagement_client.service.ProductService;
import com.example.productlayoutmanagement_client.service.StoreService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class SettingsController implements Initializable {
    private final StoreService storeService = StoreService.getInstance();
    private final ProductService productService = ProductService.getInstance();
    private List<ProductDto> products;
    private List<ProductDto> updatedProducts;
    @FXML
    private Spinner<Integer> checkingFrequencySpinner;
    @FXML
    private TableView<ProductDto> productsTable;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        updatedProducts = new ArrayList<>();

        TableColumn<ProductDto, String> nameColumn = new TableColumn<>("Товар");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        nameColumn.setOnEditCommit(event -> {
            ProductDto productDto = event.getRowValue();
            productDto.setName(event.getNewValue());
            updatedProducts.add(productDto);
        });

        TableColumn<ProductDto, Integer> storeQuantityColumn = new TableColumn<>("Количество в магазине");
        storeQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("storeQuantity"));
        storeQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        storeQuantityColumn.setOnEditCommit(event -> {
            ProductDto productDto = event.getRowValue();
            productDto.setStoreQuantity(event.getNewValue());
            updatedProducts.add(productDto);
        });

        TableColumn<ProductDto, Integer> stockQuantityColumn = new TableColumn<>("Количество на складе");
        stockQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));
        stockQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        stockQuantityColumn.setOnEditCommit(event -> {
            ProductDto productDto = event.getRowValue();
            productDto.setStockQuantity(event.getNewValue());
            updatedProducts.add(productDto);
        });

        TableColumn<ProductDto, Integer> containerQuantityColumn = new TableColumn<>("Количество в контейнере");
        containerQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("containerQuantity"));
        containerQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        containerQuantityColumn.setOnEditCommit(event -> {
            ProductDto productDto = event.getRowValue();
            productDto.setContainerQuantity(event.getNewValue());
            updatedProducts.add(productDto);
        });

        TableColumn<ProductDto, Integer> minQuantityColumn = new TableColumn<>("Мин. количество");
        minQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("minQuantity"));
        minQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        minQuantityColumn.setOnEditCommit(event -> {
            ProductDto productDto = event.getRowValue();
            productDto.setMinQuantity(event.getNewValue());
            updatedProducts.add(productDto);
        });

        TableColumn<ProductDto, Integer> maxQuantityColumn = new TableColumn<>("Макс. количество");
        maxQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("maxQuantity"));
        maxQuantityColumn.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        maxQuantityColumn.setOnEditCommit(event -> {
            ProductDto productDto = event.getRowValue();
            productDto.setMaxQuantity(event.getNewValue());
            updatedProducts.add(productDto);
        });

        productsTable.getColumns().addAll(
                nameColumn, storeQuantityColumn, stockQuantityColumn, containerQuantityColumn, minQuantityColumn, maxQuantityColumn
        );

        try {
            Store store = storeService.getStore();
            products = productService.getProducts();

            checkingFrequencySpinner.setValueFactory(
                    new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 24, store.getCheckingFrequency())
            );
            productsTable.getItems().addAll(products);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveCheckingFrequency(ActionEvent event) throws Exception {
        storeService.updateCheckingFrequency(checkingFrequencySpinner.getValue());
    }

    public void saveProducts(ActionEvent event) throws Exception {
        productService.updateProducts(updatedProducts);
    }
}
