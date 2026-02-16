package com.thoughtworks.MarsRover.controller;

import com.thoughtworks.MarsRover.domain.Plateau;
import com.thoughtworks.MarsRover.domain.RoverRobot;

/**
 * Implementation of RobotController interface
 * Manages all operations related to the RoverRobot domain model
 *
 * @author marianesfg
 * @version 1.0
 */
public class RobotControllerImpl implements RobotController {

    private Plateau currentPlateau;

    /**
     * Places a robot on the plateau with validation
     * @param plateau the plateau where the robot will be placed
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @param orientation the robot's orientation (N, E, S, or W)
     * @return a new RoverRobot instance
     * @throws IllegalArgumentException if position is outside plateau or orientation is invalid
     */
    @Override
    public RoverRobot placeRobot(Plateau plateau, int x, int y, char orientation) {
        if (!plateau.isWithinBounds(x, y)) {
            throw new IllegalArgumentException("Robot cannot be placed outside plateau bounds.");
        }

        if (!isValidOrientation(orientation)) {
            throw new IllegalArgumentException("Invalid orientation. Use N, S, E, or W.");
        }

        this.currentPlateau = plateau;

        return new RoverRobot(x, y, orientation);
    }

    /**
     * Executes a series of commands on the robot
     * @param robot the robot to control
     * @param commands a string of commands ('L', 'R', 'M')
     * @return the robot after executing all commands
     * @throws IllegalArgumentException if an invalid command is found
     */
    @Override
    public RoverRobot move(RoverRobot robot, String commands) {
        for (char command : commands.toCharArray()) {
            switch (command) {
                case 'L':
                    robot.turnLeft();
                    break;
                case 'R':
                    robot.turnRight();
                    break;
                case 'M':
                    if (currentPlateau != null) {
                        int nextX = robot.getX();
                        int nextY = robot.getY();

                        switch (robot.getOrientation()) {
                            case 'N': nextY += 1; break;
                            case 'S': nextY -= 1; break;
                            case 'E': nextX += 1; break;
                            case 'W': nextX -= 1; break;
                        }

                        if (!currentPlateau.isWithinBounds(nextX, nextY)) {
                            break;
                        }
                    }
                    robot.moveForward();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid command: " + command);
            }
        }
        return robot;
    }

    /**
     * Validates if the orientation is one of the cardinal directions
     * @param orientation the character to validate
     * @return true if orientation is valid, false otherwise
     */
    private boolean isValidOrientation(char orientation) {
        return orientation == 'N' || orientation == 'S' || orientation == 'E' || orientation == 'W';
    }
}

