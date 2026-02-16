package com.thoughtworks.MarsRover.domain;

/**
 * Domain model representing a Mars Rover Robot
 * The rover has a position (x, y) and an orientation (N, E, S, W)
 * The rover can turn left, turn right, and move forward
 *
 * @author marianesfg
 * @version 1.0
 */
public class RoverRobot {
    private int x;
    private int y;
    private char orientation; // N,E,S,W

    /**
     * @param orientation the orientation of the rover (N, E, S, or W)
     */
    public RoverRobot(int x, int y, char orientation) {
        this.x = x;
        this.y = y;
        this.orientation = orientation;
    }

    public int getX() { return x; }

    public int getY() { return y; }

    /**
     * @return the orientation (N, E, S, or W)
     */
    public char getOrientation() { return orientation; }

    /**
     * Turns the rover 90 degrees to the left
     * Does not change the position, only the orientation
     */
    public void turnLeft() {
        switch (orientation) {
            case 'N': orientation = 'W'; break;
            case 'W': orientation = 'S'; break;
            case 'S': orientation = 'E'; break;
            case 'E': orientation = 'N'; break;
        }
    }

    /**
     * Turns the rover 90 degrees to the right
     * Does not change the position, only the orientation
     */
    public void turnRight() {
        switch (orientation) {
            case 'N': orientation = 'E'; break;
            case 'E': orientation = 'S'; break;
            case 'S': orientation = 'W'; break;
            case 'W': orientation = 'N'; break;
        }
    }

    /**
     * Moves the rover one grid point forward in the direction it is facing
     * The rover's orientation remains the same
     */
    public void moveForward() {
        switch (orientation) {
            case 'N': y += 1; break;
            case 'S': y -= 1; break;
            case 'E': x += 1; break;
            case 'W': x -= 1; break;
        }
    }

    /**
     * Returns a string representation of the rover in the format "x y orientation"
     * @return string representation
     */
    @Override
    public String toString() {
        return x + " " + y + " " + orientation;
    }
}

