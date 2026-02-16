package com.thoughtworks.MarsRover.service;

import com.thoughtworks.MarsRover.controller.PlateauController;
import com.thoughtworks.MarsRover.controller.PlateauControllerImpl;
import com.thoughtworks.MarsRover.controller.RobotController;
import com.thoughtworks.MarsRover.controller.RobotControllerImpl;
import com.thoughtworks.MarsRover.domain.Plateau;
import com.thoughtworks.MarsRover.domain.RoverRobot;

/**
 * Service class that orchestrates the Mars Rover operations
 * Groups PlateauController and RobotController to solve the Mars Rover problem
 *
 * @author marianesfg
 * @version 1.0
 */
public class MarsRoverServiceImpl implements MarsRoverService {

    private PlateauController plateauController;
    private RobotController robotController;
    private Plateau currentPlateau;

    /**
     * Constructor initializes the controllers
     */
    public MarsRoverServiceImpl() {
        this.plateauController = new PlateauControllerImpl();
        this.robotController = new RobotControllerImpl();
    }

    /**
     * Creates and sets the current plateau
     * @param width the x upper-right coordinate
     * @param height the y upper-right coordinate
     * @return the created plateau
     */
    @Override
    public Plateau createPlateau(int width, int height) {
        this.currentPlateau = plateauController.createPlateau(width, height);
        return this.currentPlateau;
    }

    /**
     * Deploys a robot on the current plateau
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @param orientation the robot's orientation (N, E, S, or W)
     * @return the deployed robot
     * @throws IllegalStateException if plateau hasn't been created
     */
    @Override
    public RoverRobot deployRobot(int x, int y, char orientation) {
        if (currentPlateau == null) {
            throw new IllegalStateException("Plateau must be created before deploying a robot.");
        }
        return robotController.placeRobot(currentPlateau, x, y, orientation);
    }

    /**
     * Executes a series of commands on a robot
     * @param robot the robot to control
     * @param commands a string of commands ('L', 'R', 'M')
     * @return the robot after executing commands
     */
    @Override
    public RoverRobot executeCommands(RoverRobot robot, String commands) {
        return robotController.move(robot, commands);
    }
}

