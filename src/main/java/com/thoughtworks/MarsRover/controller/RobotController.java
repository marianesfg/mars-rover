package com.thoughtworks.MarsRover.controller;

import com.thoughtworks.MarsRover.domain.RoverRobot;
import com.thoughtworks.MarsRover.domain.Plateau;

/**
 * Controller interface for managing RoverRobot operations
 * This interface abstracts all operations related to the RoverRobot domain model
 *
 * @author marianesfg
 * @version 1.0
 */
public interface RobotController {
    /**
     * Places a robot on the plateau at the specified position and orientation
     * @param plateau the plateau where the robot will be placed
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @param orientation the robot's orientation (N, E, S, or W)
     * @return a new RoverRobot instance
     * @throws IllegalArgumentException if position is outside plateau bounds or orientation is invalid
     */
    RoverRobot placeRobot(Plateau plateau, int x, int y, char orientation);

    /**
     * Executes a series of commands on the robot
     * Commands: 'L' (turn left), 'R' (turn right), 'M' (move forward)
     * @param robot the robot to control
     * @param commands a string of commands to execute
     * @return the robot after executing all commands
     * @throws IllegalArgumentException if an invalid command is found
     */
    RoverRobot move(RoverRobot robot, String commands);
}

