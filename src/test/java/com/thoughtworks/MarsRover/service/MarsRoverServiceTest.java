package com.thoughtworks.MarsRover.service;

import com.thoughtworks.MarsRover.domain.Plateau;
import com.thoughtworks.MarsRover.domain.RoverRobot;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for MarsRoverService
 * Tests the orchestration of plateau and robot operations
 *
 * @author marianesfg
 * @version 1.0
 */
@DisplayName("MarsRoverService Tests")
public class MarsRoverServiceTest {

    private MarsRoverService service;

    @BeforeEach
    public void setUp() {
        service = new MarsRoverServiceImpl();
    }

    @Test
    @DisplayName("Should create a plateau")
    public void testCreatePlateau() {
        Plateau plateau = service.createPlateau(5, 5);
        assertNotNull(plateau);
        assertEquals(5, plateau.getWidth());
        assertEquals(5, plateau.getHeight());
    }

    @Test
    @DisplayName("Should deploy a robot on the plateau")
    public void testDeployRobot() {
        service.createPlateau(5, 5);
        RoverRobot robot = service.deployRobot(1, 2, 'N');
        assertNotNull(robot);
        assertEquals(1, robot.getX());
        assertEquals(2, robot.getY());
        assertEquals('N', robot.getOrientation());
    }

    @Test
    @DisplayName("Should throw exception when deploying robot without plateau")
    public void testDeployRobotWithoutPlateau() {
        assertThrows(IllegalStateException.class, () -> {
            service.deployRobot(1, 2, 'N');
        });
    }

    @Test
    @DisplayName("Should execute commands on a robot")
    public void testExecuteCommands() {
        service.createPlateau(5, 5);
        RoverRobot robot = service.deployRobot(1, 2, 'N');
        RoverRobot result = service.executeCommands(robot, "LMLMLMLMM");
        assertEquals("1 3 N", result.toString());
    }

    @Test
    @DisplayName("Should process first rover: 1 2 N with LMLMLMLMM")
    public void testFirstRoverScenario() {
        service.createPlateau(5, 5);
        RoverRobot robot = service.deployRobot(1, 2, 'N');
        RoverRobot result = service.executeCommands(robot, "LMLMLMLMM");
        assertEquals("1 3 N", result.toString());
    }

    @Test
    @DisplayName("Should process second rover: 3 3 E with MMRMMRMRRM")
    public void testSecondRoverScenario() {
        service.createPlateau(5, 5);
        RoverRobot robot = service.deployRobot(3, 3, 'E');
        RoverRobot result = service.executeCommands(robot, "MMRMMRMRRM");
        assertEquals("5 1 E", result.toString());
    }

    @Test
    @DisplayName("Should handle multiple rovers sequentially")
    public void testMultipleRovers() {
        service.createPlateau(5, 5);

        RoverRobot robot1 = service.deployRobot(1, 2, 'N');
        RoverRobot result1 = service.executeCommands(robot1, "LMLMLMLMM");
        assertEquals("1 3 N", result1.toString());

        RoverRobot robot2 = service.deployRobot(3, 3, 'E');
        RoverRobot result2 = service.executeCommands(robot2, "MMRMMRMRRM");
        assertEquals("5 1 E", result2.toString());
    }
}

