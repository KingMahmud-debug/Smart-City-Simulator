package com.smartcity.smartcitysimulator;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Concrete class representing a Bus.
 * Adds variety to the simulation.
 */
public class Bus extends Vehicle {

    public Bus(double x, double y, double speed) {
        super(x, y, speed);
    }

    @Override
    public void draw(GraphicsContext gc) {
        // Draw Bus Body
        gc.setFill(Color.ORANGE);
        gc.fillRect(x, y, 100, 40); // Buses are larger than cars

        // Draw Windows
        gc.setFill(Color.LIGHTBLUE);
        for(int i = 0; i < 4; i++) {
            gc.fillRect(x + 5 + (i * 25), y + 5, 20, 15);
        }

        // Draw Wheels
        gc.setFill(Color.BLACK);
        gc.fillOval(x + 10, y + 35, 15, 15);
        gc.fillOval(x + 75, y + 35, 15, 15);
    }
}
