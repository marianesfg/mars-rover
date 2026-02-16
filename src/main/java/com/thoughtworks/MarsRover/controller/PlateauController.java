package com.thoughtworks.MarsRover.controller;

import com.thoughtworks.MarsRover.domain.Plateau;

/**
 * Controller interface for managing Plateau operations
 * This interface abstracts all operations related to the Plateau domain model
 *
 * @author marianesfg
 * @version 1.0
 */
public interface PlateauController {
    /**
     * Creates a new Plateau with the specified width and height
     * @param width the x upper-right coordinate
     * @param height the y upper-right coordinate
     * @return a new Plateau instance
     * @throws IllegalArgumentException if width or height is negative
     */
    Plateau createPlateau(int width, int height);

    /**
     * Checks if a given position is inside the plateau
     * @param plateau the plateau to check
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is within bounds, false otherwise
     */
    boolean isInside(Plateau plateau, int x, int y);
}

