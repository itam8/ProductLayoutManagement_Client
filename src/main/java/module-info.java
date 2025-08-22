module com.example.productlayoutmanagement_client {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires static lombok;
    requires org.apache.httpcomponents.httpclient;
    requires org.apache.httpcomponents.httpcore;
    requires org.json;
    requires Java.WebSocket;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires com.fasterxml.jackson.databind;


    opens com.example.productlayoutmanagement_client to javafx.fxml;
    exports com.example.productlayoutmanagement_client;
    exports com.example.productlayoutmanagement_client.controller;
    opens com.example.productlayoutmanagement_client.controller to javafx.fxml;
    exports com.example.productlayoutmanagement_client.repository;
    opens com.example.productlayoutmanagement_client.repository to javafx.fxml;
    exports com.example.productlayoutmanagement_client.service;
    opens com.example.productlayoutmanagement_client.service to javafx.fxml;
    exports com.example.productlayoutmanagement_client.dto;
    opens com.example.productlayoutmanagement_client.dto to javafx.fxml;
    exports com.example.productlayoutmanagement_client.model;
    opens com.example.productlayoutmanagement_client.model to javafx.fxml;
}