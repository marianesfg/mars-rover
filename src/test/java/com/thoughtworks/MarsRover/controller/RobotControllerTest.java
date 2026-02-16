package com.thoughtworks.MarsRover.controller;

import com.thoughtworks.MarsRover.domain.Plateau;
import com.thoughtworks.MarsRover.domain.RoverRobot;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for RobotController
 * Tests robot placement, movement, and boundary validation
 *
 * @author marianesfg
 * @version 1.0
 */
@DisplayName("RobotController Tests")
public class RobotControllerTest {

    private RobotController controller;
    private Plateau plateau;

    @BeforeEach
    public void setUp() {
        controller = new RobotControllerImpl();
        plateau = new Plateau(5, 5);
    }

    @Test
    @DisplayName("Should place robot at valid position")
    public void testPlaceRobotValid() {
        RoverRobot robot = controller.placeRobot(plateau, 1, 2, 'N');
        assertNotNull(robot);
        assertEquals(1, robot.getX());
        assertEquals(2, robot.getY());
        assertEquals('N', robot.getOrientation());
    }

    @Test
    @DisplayName("Should throw exception when placing robot outside plateau")
    public void testPlaceRobotOutsidePlateau() {
        assertThrows(IllegalArgumentException.class, () -> {
            controller.placeRobot(plateau, 6, 5, 'N');
        });
    }

    @Test
    @DisplayName("Should throw exception for invalid orientation")
    public void testPlaceRobotInvalidOrientation() {
        assertThrows(IllegalArgumentException.class, () -> {
            controller.placeRobot(plateau, 1, 2, 'X');
        });
    }

    @Test
    @DisplayName("Should execute left turn command")
    public void testMoveLeft() {
        RoverRobot robot = controller.placeRobot(plateau, 1, 2, 'N');
        RoverRobot result = controller.move(robot, "L");
        assertEquals('W', result.getOrientation());
        assertEquals(1, result.getX());
        assertEquals(2, result.getY());
    }

    @Test
    @DisplayName("Should execute right turn command")
    public void testMoveRight() {
        RoverRobot robot = controller.placeRobot(plateau, 1, 2, 'N');
        RoverRobot result = controller.move(robot, "R");
        assertEquals('E', result.getOrientation());
        assertEquals(1, result.getX());
        assertEquals(2, result.getY());
    }

    @Test
    @DisplayName("Should execute move forward command")
    public void testMoveForward() {
        RoverRobot robot = controller.placeRobot(plateau, 1, 2, 'N');
        RoverRobot result = controller.move(robot, "M");
        assertEquals('N', result.getOrientation());
        assertEquals(1, result.getX());
        assertEquals(3, result.getY());
    }

    @Test
    @DisplayName("Should execute sequence of commands")
    public void testMoveSequence() {
        RoverRobot robot = controller.placeRobot(plateau, 1, 2, 'N');
        RoverRobot result = controller.move(robot, "LMLMLMLMM");
        assertEquals('N', result.getOrientation());
        assertEquals(1, result.getX());
        assertEquals(3, result.getY());
    }

    @Test
    @DisplayName("Should throw exception for invalid command")
    public void testMoveInvalidCommand() {
        RoverRobot robot = controller.placeRobot(plateau, 1, 2, 'N');
        assertThrows(IllegalArgumentException.class, () -> {
            controller.move(robot, "X");
        });
    }

    @Test
    @DisplayName("Should handle movement at plateau boundaries")
    public void testMoveBoundaries() {
        RoverRobot robot = controller.placeRobot(plateau, 5, 5, 'N');
        RoverRobot result = controller.move(robot, "M");
        // Should not move outside bounds
        assertEquals(5, result.getX());
        assertEquals(5, result.getY());
    }

    @Test
    @DisplayName("Should execute test case 2: 3 3 E with MMRMMRMRRM")
    public void testRoverPath2() {
        RoverRobot robot = controller.placeRobot(plateau, 3, 3, 'E');
        RoverRobot result = controller.move(robot, "MMRMMRMRRM");
        // Expected: 5 1 E
        assertEquals(5, result.getX());
        assertEquals(1, result.getY());
        assertEquals('E', result.getOrientation());
    }
}

