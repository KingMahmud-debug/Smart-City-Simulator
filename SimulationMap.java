package com.smartcity.smartcitysimulator;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The core logic container.
 * Manages the list of vehicles, traffic lights, and background environment.
 * Updated to support dynamic vehicle addition.
 */
public class SimulationMap {
    private List<Vehicle> vehicles;
    private TrafficLight trafficLight;

    public SimulationMap() {
        vehicles = new ArrayList<>();

        // Initial setup: Adding diverse vehicles to demonstrate Polymorphism
        vehicles.add(new Car(0, 260, 3));         // Fast Car
        vehicles.add(new Bus(-200, 240, 1.5));    // Slow Bus
        vehicles.add(new Car(-400, 260, 4));      // Another Fast Car

        // Initialize Traffic Light at a specific position
        trafficLight = new TrafficLight(450, 180);
    }

    // --- NEW FEATURE: Add a car dynamically with random speed ---
    public void addRandomCar() {
        // Generate random speed between 2.0 and 5.0
        double randomSpeed = 2.0 + Math.random() * 3.0;
        // Add new car starting off-screen (x = -100)
        vehicles.add(new Car(-100, 260, randomSpeed));
    }

    // --- NEW FEATURE: Add a bus dynamically with random speed ---
    public void addRandomBus() {
        // Generate random speed between 1.0 and 2.5 (Buses are slower)
        double randomSpeed = 1.0 + Math.random() * 1.5;
        // Add new bus starting off-screen
        vehicles.add(new Bus(-150, 240, randomSpeed));
    }

    public void update() {
        trafficLight.update();

        for (Vehicle v : vehicles) {
            // Collision Logic: Stop if light is Red AND vehicle is close AND behind the light
            double distanceToLight = trafficLight.getX() - v.getX();

            // If light is RED and vehicle is within 80 pixels behind the light
            if (trafficLight.isRed() && distanceToLight > 0 && distanceToLight < 80) {
                v.setStopped(true);
            } else {
                v.setStopped(false);
            }
            v.update();
        }
    }

    public void draw(GraphicsContext gc) {
        // 1. Draw Environment (Grass)
        gc.setFill(Color.web("#81c784")); // Soft Green
        gc.fillRect(0, 0, 850, 600);

        // 2. Draw Road
        gc.setFill(Color.web("#424242")); // Dark Asphalt
        gc.fillRect(0, 220, 850, 100);

        // 3. Draw Lane Markings
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(3);
        gc.setLineDashes(20); // Dashed lines
        gc.strokeLine(0, 270, 850, 270);
        gc.setLineDashes(0); // Reset dashes

        // 4. Draw Buildings (Background decoration)
        drawBuilding(gc, 50, 50, Color.BROWN);
        drawBuilding(gc, 250, 20, Color.DARKSLATEBLUE);
        drawBuilding(gc, 600, 60, Color.CHOCOLATE);

        // 5. Draw Dynamic Objects
        trafficLight.draw(gc);
        for (Vehicle v : vehicles) {
            v.draw(gc);
        }
    }

    // Helper method to draw simple buildings
    private void drawBuilding(GraphicsContext gc, double x, double y, Color color) {
        gc.setFill(color);
        gc.fillRect(x, y, 100, 150);

        // Windows
        gc.setFill(Color.LIGHTYELLOW);
        gc.fillRect(x + 20, y + 20, 20, 20);
        gc.fillRect(x + 60, y + 20, 20, 20);
        gc.fillRect(x + 20, y + 60, 20, 20);
        gc.fillRect(x + 60, y + 60, 20, 20);
    }

    public int getVehicleCount() {
        return vehicles.size();
    }
}