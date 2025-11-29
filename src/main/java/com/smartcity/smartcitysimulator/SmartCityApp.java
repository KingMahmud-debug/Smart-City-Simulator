package com.smartcity.smartcitysimulator;

import javafx.application.Application;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * Main Application Entry Point.
 * Sets up the GUI, Dashboard, and Animation Loop.
 * Includes controls for adding vehicles dynamically.
 */
public class SmartCityApp extends Application {

    private SimulationMap map;
    private AnimationTimer timer;
    private boolean isRunning = true; // To control pause/play

    @Override
    public void start(Stage stage) {
        // Root Layout
        BorderPane root = new BorderPane();

        // --- 1. Top Header ---
        Label titleLabel = new Label("Smart City Traffic Simulator");
        titleLabel.setFont(new Font("Arial", 24));
        titleLabel.setTextFill(Color.DARKSLATEGRAY);
        HBox header = new HBox(titleLabel);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(10));
        header.setStyle("-fx-background-color: #e0f7fa;");
        root.setTop(header);

        // --- 2. Center Simulation Canvas ---
        Canvas canvas = new Canvas(800, 450);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        root.setCenter(canvas);

        map = new SimulationMap(); // Initialize Map

        // --- 3. Bottom Control Panel ---

        // Standard Controls
        Button btnPause = new Button("Pause");
        Button btnResume = new Button("Resume");

        // New Feature Controls
        Button btnAddCar = new Button("Add Car (+)");
        Button btnAddBus = new Button("Add Bus (+)");

        // Status Monitor
        Label statusLabel = new Label("Vehicles: " + map.getVehicleCount());
        statusLabel.setFont(new Font("Arial", 14));

        // Styling Buttons
        String baseStyle = "-fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;";
        btnPause.setStyle(baseStyle + "-fx-background-color: #d32f2f;"); // Red
        btnResume.setStyle(baseStyle + "-fx-background-color: #388e3c;"); // Green
        btnAddCar.setStyle(baseStyle + "-fx-background-color: #1976D2;"); // Blue
        btnAddBus.setStyle(baseStyle + "-fx-background-color: #F57C00;"); // Orange

        // --- Button Logic / Event Handling ---

        btnPause.setOnAction(e -> {
            isRunning = false;
            btnPause.setDisable(true);
            btnResume.setDisable(false);
        });

        btnResume.setOnAction(e -> {
            isRunning = true;
            btnPause.setDisable(false);
            btnResume.setDisable(true);
        });

        // Add Car Logic
        btnAddCar.setOnAction(e -> {
            map.addRandomCar();
            // Note: The label will update automatically in the animation loop
        });

        // Add Bus Logic
        btnAddBus.setOnAction(e -> {
            map.addRandomBus();
        });

        // Initial button state
        btnResume.setDisable(true);

        // Layout for Controls
        HBox controls = new HBox(15, btnPause, btnResume, btnAddCar, btnAddBus, statusLabel);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(15));
        controls.setStyle("-fx-background-color: #cfd8dc;");
        root.setBottom(controls);

        // --- 4. Game Loop ---
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (isRunning) {
                    map.update(); // Update logic only if running
                }
                map.draw(gc); // Always draw (so screen doesn't go blank)

                // Real-time update of vehicle count on UI
                statusLabel.setText("Vehicles: " + map.getVehicleCount());
            }
        };
        timer.start();

        // --- 5. Stage Setup ---
        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("OOP Project - Smart City Simulator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}