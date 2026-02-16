package com.thoughtworks.MarsRover.service;

import com.thoughtworks.MarsRover.domain.Plateau;
import com.thoughtworks.MarsRover.domain.RoverRobot;

/**
 * Service interface that orchestrates Mars Rover operations
 * Groups PlateauController and RobotController operations to solve the Mars Rover problem
 *
 * @author  marianesfg
 * @version 1.0
 */
public interface MarsRoverService {
    /**
     * Creates a new Plateau
     * @param width the x upper-right coordinate
     * @param height the y upper-right coordinate
     * @return a new Plateau instance
     */
    Plateau createPlateau(int width, int height);

    /**
     * Deploys a robot on the current plateau
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @param orientation the robot's orientation (N, E, S, or W)
     * @return a new RoverRobot instance
     */
    RoverRobot deployRobot(int x, int y, char orientation);

    /**
     * Executes a series of commands on a robot
     * @param robot the robot to control
     * @param commands a string of commands ('L', 'R', 'M')
     * @return the robot after executing all commands
     */
    RoverRobot executeCommands(RoverRobot robot, String commands);
}

