package com.example.productlayoutmanagement_client.model;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import lombok.Data;

@Data
public class ParkingLotView {
    private final Double LENGTH = 20.0;
    private Rectangle rectangle;

    public ParkingLotView(Double x, Double y) {
        rectangle = new Rectangle(x, y, LENGTH, LENGTH);
        rectangle.setFill(Color.WHITE);
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(1);
    }
}
