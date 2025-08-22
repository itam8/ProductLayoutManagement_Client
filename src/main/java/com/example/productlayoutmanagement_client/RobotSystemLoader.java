package com.example.productlayoutmanagement_client;

import com.example.productlayoutmanagement_client.dto.CommandDto;
import com.example.productlayoutmanagement_client.dto.StateDto;
import com.example.productlayoutmanagement_client.model.*;
import com.example.productlayoutmanagement_client.service.ShelfService;
import com.example.productlayoutmanagement_client.service.StoreService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RobotSystemLoader {
    private static final RobotSystemLoader INSTANCE = new RobotSystemLoader();
    private final ShelfService shelfService = ShelfService.getInstance();
    private final StoreService storeService = StoreService.getInstance();
    private final RobotsUpdater robotsUpdater = RobotsUpdater.getInstance();
    private List<ShelfView> shelfViews;
    private List<ParkingLotView> parkingLotViews;
    private List<SchemeNode> pathScheme;
    private List<RobotView> robotViews;

    public static RobotSystemLoader getInstance() { return INSTANCE; }

    public void load(Pane pane) {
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

            robotsUpdater.setStoreId(store.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        shelfViews.stream().map(ShelfView::getRectangle).forEach(pane.getChildren()::add);
        shelfViews.forEach(shelfView -> {
            Label label = new Label(shelfView.getProductName());
            label.setLayoutX(shelfView.getRectangle().getX() + 2);
            label.setLayoutY(shelfView.getRectangle().getY());
            label.setFont(Font.font(10));
            pane.getChildren().add(label);
        });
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

        robotViews = new ArrayList<>();
        for(int i = 0; i < parkingLotViews.size(); i++) robotViews.add(new RobotView());
        robotViews.forEach(robotView -> pane.getChildren().addAll(robotView.getCircle(), robotView.getRectangle()));
        robotsUpdater.setRobotViews(robotViews);

        robotsUpdater.start();
    }
}
