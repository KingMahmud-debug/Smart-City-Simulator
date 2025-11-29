package com.smartcity.smartcitysimulator;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Concrete class representing a Car.
 * Demonstrates Inheritance and Polymorphism.
 */
public class Car extends Vehicle {

    public Car(double x, double y, double speed) {
        super(x, y, speed);
    }

    @Override
    public void draw(GraphicsContext gc) {
        // Draw Car Body
        gc.setFill(Color.CRIMSON); // Red sports car
        gc.fillRect(x, y + 10, 60, 20);

        // Draw Car Roof (Trapezoid shape using polygon logic simulated by rect here)
        gc.setFill(Color.DARKRED);
        gc.fillRect(x + 10, y, 40, 10);

        // Draw Wheels
        gc.setFill(Color.BLACK);
        gc.fillOval(x + 5, y + 25, 12, 12);
        gc.fillOval(x + 45, y + 25, 12, 12);
    }
}
