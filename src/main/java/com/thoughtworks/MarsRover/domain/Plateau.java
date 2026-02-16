package com.thoughtworks.MarsRover.domain;

/**
 * Domain model representing a Mars Plateau
 * The plateau is a rectangular grid defined by its width and height
 * The lower-left corner is assumed to be at coordinates (0, 0)
 *
 * @author marianesfg
 * @version 1.0
 */
public class Plateau {
    private final int width;
    private final int height;

    public Plateau(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}

