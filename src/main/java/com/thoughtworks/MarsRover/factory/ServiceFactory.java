package com.thoughtworks.MarsRover.factory;

import com.thoughtworks.MarsRover.controller.PlateauController;
import com.thoughtworks.MarsRover.controller.PlateauControllerImpl;
import com.thoughtworks.MarsRover.controller.RobotController;
import com.thoughtworks.MarsRover.controller.RobotControllerImpl;
import com.thoughtworks.MarsRover.service.MarsRoverService;
import com.thoughtworks.MarsRover.service.MarsRoverServiceImpl;

/**
 * Singleton factory class that provides instances of all services and controllers
 * This pattern ensures single instances of each service/controller in the application
 */
public class ServiceFactory {
    private static ServiceFactory instance;

    private PlateauController plateauController;
    private RobotController robotController;
    private MarsRoverService marsRoverService;

    private ServiceFactory() {
        this.plateauController = new PlateauControllerImpl();
        this.robotController = new RobotControllerImpl();
        this.marsRoverService = new MarsRoverServiceImpl();
    }

    public static ServiceFactory getInstance() {
        if (instance == null) {
            instance = new ServiceFactory();
        }
        return instance;
    }

    public PlateauController getPlateauController() {
        return plateauController;
    }

    public RobotController getRobotController() {
        return robotController;
    }

    public MarsRoverService getMarsRoverService() {
        return marsRoverService;
    }
}

