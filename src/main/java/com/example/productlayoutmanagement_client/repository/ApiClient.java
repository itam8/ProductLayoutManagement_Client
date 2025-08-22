package com.example.productlayoutmanagement_client.repository;

import com.example.productlayoutmanagement_client.dto.*;
import com.example.productlayoutmanagement_client.UserInformation;
import com.example.productlayoutmanagement_client.model.Store;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.List;

public class ApiClient {
    private static final String BASE_URL = "http://localhost:8080";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void login(String login, String password) throws Exception {
        AuthRequest authRequest = new AuthRequest(login, password);
        String requestBody = mapper.writeValueAsString(authRequest);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() == 200) {
            AuthResponse authResponse = mapper.readValue(response.body(), AuthResponse.class);
            UserInformation.setId(authResponse.getId());
            UserInformation.setLogin(login);
            UserInformation.setRole(authResponse.getRole());
            UserInformation.setToken(authResponse.getToken());
        } else {
            throw new RuntimeException("Ошибка аутентификации: " + response.body());
        }
    }

    public static List<ShelfDto> getShelves() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/shelves?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(response.body(), new TypeReference<>() {});
    }

    public static void updateShelves(List<ShelfDto> shelves) throws Exception {
        String requestBody = mapper.writeValueAsString(shelves);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/shelves?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void removeShelves(List<Long> ids) throws Exception {
        String requestBody = mapper.writeValueAsString(ids);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/shelves"))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .header("Content-Type", "application/json")
                .method("DELETE", HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static Store getStore() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/stores?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(response.body(), Store.class);
    }

    public static void updateStore(StorePutDto storePutDto) throws Exception {
        String requestBody = mapper.writeValueAsString(storePutDto);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/stores?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static List<ProductDto> getProducts() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/products?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(response.body(), new TypeReference<>() {});
    }

    public static void updateProducts(List<ProductDto> products) throws Exception {
        String requestBody = mapper.writeValueAsString(products);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/products?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static List<NotificationDto> getNotifications() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/notifications?id=" + UserInformation.getId()))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        mapper.registerModule(new JavaTimeModule());
        return mapper.readValue(response.body(), new TypeReference<>() {});
    }

    public static List<ProductConsumptionDto> getProductsConsumption(LocalDate startDate, LocalDate endDate) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + String.format("/products-consumption?id=%d&start=%s&end=%s",
                        UserInformation.getId(), startDate, endDate)))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(response.body(), new TypeReference<>() {});
    }
}
