package com.example.productlayoutmanagement_client.model;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import lombok.Data;

@Data
public class RobotView {
    Circle circle;
    Rectangle rectangle;

    public RobotView() {
        circle = new Circle(10);
        rectangle = new Rectangle();
        rectangle.setWidth(10);
        rectangle.setHeight(10);
        rectangle.setFill(Color.BROWN);
        rectangle.setVisible(false);
    }
}
