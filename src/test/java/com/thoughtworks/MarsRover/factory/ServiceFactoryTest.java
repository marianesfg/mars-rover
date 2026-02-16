package com.thoughtworks.MarsRover.factory;

import com.thoughtworks.MarsRover.controller.PlateauController;
import com.thoughtworks.MarsRover.controller.RobotController;
import com.thoughtworks.MarsRover.service.MarsRoverService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for ServiceFactory
 * Tests the singleton pattern and service retrieval
 *
 * @author marianesfg
 * @version 1.0
 */
@DisplayName("ServiceFactory Tests")
public class ServiceFactoryTest {

    @Test
    @DisplayName("Should return singleton instance")
    public void testGetInstance() {
        ServiceFactory instance1 = ServiceFactory.getInstance();
        ServiceFactory instance2 = ServiceFactory.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    @DisplayName("Should return a PlateauController")
    public void testGetPlateauController() {
        ServiceFactory factory = ServiceFactory.getInstance();
        PlateauController controller = factory.getPlateauController();
        assertNotNull(controller);
    }

    @Test
    @DisplayName("Should return the same PlateauController instance")
    public void testGetPlateauControllerSingleton() {
        ServiceFactory factory = ServiceFactory.getInstance();
        PlateauController controller1 = factory.getPlateauController();
        PlateauController controller2 = factory.getPlateauController();
        assertSame(controller1, controller2);
    }

    @Test
    @DisplayName("Should return a RobotController")
    public void testGetRobotController() {
        ServiceFactory factory = ServiceFactory.getInstance();
        RobotController controller = factory.getRobotController();
        assertNotNull(controller);
    }

    @Test
    @DisplayName("Should return the same RobotController instance")
    public void testGetRobotControllerSingleton() {
        ServiceFactory factory = ServiceFactory.getInstance();
        RobotController controller1 = factory.getRobotController();
        RobotController controller2 = factory.getRobotController();
        assertSame(controller1, controller2);
    }

    @Test
    @DisplayName("Should return a MarsRoverService")
    public void testGetMarsRoverService() {
        ServiceFactory factory = ServiceFactory.getInstance();
        MarsRoverService service = factory.getMarsRoverService();
        assertNotNull(service);
    }

    @Test
    @DisplayName("Should return the same MarsRoverService instance")
    public void testGetMarsRoverServiceSingleton() {
        ServiceFactory factory = ServiceFactory.getInstance();
        MarsRoverService service1 = factory.getMarsRoverService();
        MarsRoverService service2 = factory.getMarsRoverService();
        assertSame(service1, service2);
    }
}

