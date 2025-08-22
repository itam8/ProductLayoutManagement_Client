package com.example.productlayoutmanagement_client.model;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import lombok.Data;

@Data
public class ShelfView {
    private Long id;
    private Type type;
    private String productName;
    private Rectangle rectangle;
    private boolean updated;

    public ShelfView(Long id, Double x, Double y, Double length, Double width, Type type, String productName) {
        this.id = id;
        this.type = type;
        this.productName = productName;
        rectangle = new Rectangle(x, y, width, length);
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(1);
        if(type == Type.STORE) rectangle.setFill(Color.LIGHTGRAY);
        else rectangle.setFill(Color.LIGHTSLATEGRAY);
    }
}
