package com.smartcity.smartcitysimulator;

import javafx.scene.canvas.GraphicsContext;

/**
 * Abstract class representing a generic vehicle.
 * Implements core OOP principles like Abstraction and Encapsulation.
 */
public abstract class Vehicle {
    protected double x, y;      // Position of the vehicle
    protected double speed;     // Movement speed
    protected boolean stopped;  // State to check if vehicle is stopped by traffic light

    public Vehicle(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.stopped = false;
    }

    // Updates the vehicle's position
    public void update() {
        if (!stopped) {
            x += speed; // Move forward

            // Loop the vehicle: if it goes off-screen, reset to start
            if (x > 850) {
                x = -150;
            }
        }
    }

    public void setStopped(boolean stopped) {
        this.stopped = stopped;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    // Abstract method: Each child class must implement its own drawing logic
    public abstract void draw(GraphicsContext gc);
}