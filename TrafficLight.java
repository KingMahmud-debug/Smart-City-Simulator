package com.smartcity.smartcitysimulator;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Manages traffic light state and rendering.
 */
public class TrafficLight {
    private double x, y;
    private boolean isRed;       // Current state: Red or Green
    private long lastSwitchTime; // Timestamp for timer

    public TrafficLight(double x, double y) {
        this.x = x;
        this.y = y;
        this.isRed = true; // Start with Red light
        this.lastSwitchTime = System.currentTimeMillis();
    }

    // Automatically toggles light every 3 seconds
    public void update() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastSwitchTime > 3000) { // 3000 ms = 3 seconds
            isRed = !isRed; // Toggle state
            lastSwitchTime = currentTime;
        }
    }

    public void draw(GraphicsContext gc) {
        // Draw Pole
        gc.setFill(Color.DARKGRAY);
        gc.fillRect(x + 10, y, 10, 60);

        // Draw Light Box
        gc.setFill(Color.BLACK);
        gc.fillRect(x, y - 50, 30, 60);

        // Draw Red Light
        if (isRed) {
            gc.setFill(Color.RED);
            gc.setEffect(new javafx.scene.effect.Glow(0.8)); // Add glow effect
        } else {
            gc.setFill(Color.DARKRED); // Dimmed when off
            gc.setEffect(null);
        }
        gc.fillOval(x + 5, y - 45, 20, 20);

        // Draw Green Light
        if (!isRed) {
            gc.setFill(Color.LIME);
            gc.setEffect(new javafx.scene.effect.Glow(0.8));
        } else {
            gc.setFill(Color.DARKGREEN);
            gc.setEffect(null);
        }
        gc.fillOval(x + 5, y - 20, 20, 20);

        // Reset effect for other drawings
        gc.setEffect(null);
    }

    public boolean isRed() { return isRed; }
    public double getX() { return x; }
}
