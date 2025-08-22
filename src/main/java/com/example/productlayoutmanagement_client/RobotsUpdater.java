package com.example.productlayoutmanagement_client;

import com.example.productlayoutmanagement_client.dto.CommandDto;
import com.example.productlayoutmanagement_client.dto.StateDto;
import com.example.productlayoutmanagement_client.model.RobotView;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RobotsUpdater {
    private static final RobotsUpdater INSTANCE = new RobotsUpdater();
    private static final String URL = "http://localhost:8080/robots";
    private static final int UPDATE_DELAY_MS = 50;
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    @Setter
    private List<RobotView> robotViews;
    @Setter
    private Long storeId;

    public static RobotsUpdater getInstance() { return INSTANCE; }

    public void sendMoveCommand(CommandDto commandDto) {
        try {
            commandDto.setStoreId(storeId);
            String requestBody = mapper.writeValueAsString(commandDto);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("Authorization", "Bearer " + UserInformation.getToken())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void start() {
        scheduler.scheduleAtFixedRate(this::getRobotPositions, 0, UPDATE_DELAY_MS, TimeUnit.MILLISECONDS);
    }

    public void stop() {
        scheduler.shutdown();
    }

    private void getRobotPositions() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL + "?store-id=" + storeId))
                .header("Authorization", "Bearer " + UserInformation.getToken())
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            List<StateDto> states = mapper.readValue(response.body(), new TypeReference<>() {});

            Platform.runLater(() -> updateRobotPositions(states));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateRobotPositions(List<StateDto> states) {
        for(int i = 0; i < robotViews.size(); i++) {
            double x = states.get(i).getX();
            double y = states.get(i).getY();
            RobotView robotView = robotViews.get(i);
            Rectangle rectangle = robotView.getRectangle();

            rectangle.setX(x - rectangle.getWidth() / 2);
            rectangle.setY(y - rectangle.getHeight() / 2);
            robotView.getCircle().setCenterX(x);
            robotView.getCircle().setCenterY(y);

            rectangle.setVisible(states.get(i).isContainerMoving());
        }
    }
}
