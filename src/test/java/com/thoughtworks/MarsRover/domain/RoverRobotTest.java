package com.thoughtworks.MarsRover.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for RoverRobot domain class
 * Tests rover position, orientation changes, and movement functionality
 *
 * @author marianesfg
 * @version 1.0
 */
@DisplayName("RoverRobot Tests")
public class RoverRobotTest {

    private RoverRobot robot;

    @BeforeEach
    public void setUp() {
        robot = new RoverRobot(0, 0, 'N');
    }

    @Test
    @DisplayName("Should create rover with correct initial position")
    public void testCreateRover() {
        assertEquals(0, robot.getX());
        assertEquals(0, robot.getY());
        assertEquals('N', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn left from North to West")
    public void testTurnLeftFromNorth() {
        robot.turnLeft();
        assertEquals('W', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn left from West to South")
    public void testTurnLeftFromWest() {
        robot = new RoverRobot(0, 0, 'W');
        robot.turnLeft();
        assertEquals('S', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn left from South to East")
    public void testTurnLeftFromSouth() {
        robot = new RoverRobot(0, 0, 'S');
        robot.turnLeft();
        assertEquals('E', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn left from East to North")
    public void testTurnLeftFromEast() {
        robot = new RoverRobot(0, 0, 'E');
        robot.turnLeft();
        assertEquals('N', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn right from North to East")
    public void testTurnRightFromNorth() {
        robot.turnRight();
        assertEquals('E', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn right from East to South")
    public void testTurnRightFromEast() {
        robot = new RoverRobot(0, 0, 'E');
        robot.turnRight();
        assertEquals('S', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn right from South to West")
    public void testTurnRightFromSouth() {
        robot = new RoverRobot(0, 0, 'S');
        robot.turnRight();
        assertEquals('W', robot.getOrientation());
    }

    @Test
    @DisplayName("Should turn right from West to North")
    public void testTurnRightFromWest() {
        robot = new RoverRobot(0, 0, 'W');
        robot.turnRight();
        assertEquals('N', robot.getOrientation());
    }

    @Test
    @DisplayName("Should move forward North (increase Y)")
    public void testMoveForwardNorth() {
        robot.moveForward();
        assertEquals(0, robot.getX());
        assertEquals(1, robot.getY());
        assertEquals('N', robot.getOrientation());
    }

    @Test
    @DisplayName("Should move forward South (decrease Y)")
    public void testMoveForwardSouth() {
        robot = new RoverRobot(0, 5, 'S');
        robot.moveForward();
        assertEquals(0, robot.getX());
        assertEquals(4, robot.getY());
        assertEquals('S', robot.getOrientation());
    }

    @Test
    @DisplayName("Should move forward East (increase X)")
    public void testMoveForwardEast() {
        robot = new RoverRobot(0, 0, 'E');
        robot.moveForward();
        assertEquals(1, robot.getX());
        assertEquals(0, robot.getY());
        assertEquals('E', robot.getOrientation());
    }

    @Test
    @DisplayName("Should move forward West (decrease X)")
    public void testMoveForwardWest() {
        robot = new RoverRobot(5, 0, 'W');
        robot.moveForward();
        assertEquals(4, robot.getX());
        assertEquals(0, robot.getY());
        assertEquals('W', robot.getOrientation());
    }

    @Test
    @DisplayName("Should return correct string representation")
    public void testToString() {
        robot = new RoverRobot(1, 2, 'N');
        assertEquals("1 2 N", robot.toString());
    }

    @Test
    @DisplayName("Test rover path: 1 2 N with LMLMLMLMM")
    public void testRoverPath1() {
        robot = new RoverRobot(1, 2, 'N');
        // L - turn left to W
        robot.turnLeft();
        assertEquals('W', robot.getOrientation());
        // M - move forward
        robot.moveForward();
        assertEquals(0, robot.getX());
        // L - turn left to S
        robot.turnLeft();
        assertEquals('S', robot.getOrientation());
        // M - move forward
        robot.moveForward();
        assertEquals(1, robot.getY());
        // L - turn left to E
        robot.turnLeft();
        assertEquals('E', robot.getOrientation());
        // M - move forward
        robot.moveForward();
        assertEquals(1, robot.getX());
        // L - turn left to N
        robot.turnLeft();
        assertEquals('N', robot.getOrientation());
        // M - move forward
        robot.moveForward();
        assertEquals(2, robot.getY());
        // M - move forward again
        robot.moveForward();
        assertEquals(3, robot.getY());
        // Expected: 1 3 N
        assertEquals("1 3 N", robot.toString());
    }
}

