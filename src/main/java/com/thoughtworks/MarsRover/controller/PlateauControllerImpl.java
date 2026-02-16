package com.thoughtworks.MarsRover.controller;

import com.thoughtworks.MarsRover.domain.Plateau;

/**
 * Implementation of PlateauController interface
 * Manages all operations related to the Plateau domain model
 *
 * @author marianesfg
 * @version 1.0
 */
public class PlateauControllerImpl implements PlateauController {

    /**
     * Creates a new Plateau with validation
     * @param maxX the x upper-right coordinate
     * @param maxY the y upper-right coordinate
     * @return a new Plateau instance
     * @throws IllegalArgumentException if coordinates are negative
     */
    @Override
    public Plateau createPlateau(int maxX, int maxY) {
        if (maxX < 0 || maxY < 0) {
            throw new IllegalArgumentException("Plateau coordinates must be non-negative numbers.");
        }
        return new Plateau(maxX, maxY);
    }

    /**
     * Checks if a position is inside the plateau
     * @param plateau the plateau to check
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return true if position is within bounds, false otherwise
     */
    @Override
    public boolean isInside(Plateau plateau, int x, int y) {
        return plateau.isWithinBounds(x, y);
    }
}