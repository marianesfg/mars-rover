package com.thoughtworks.MarsRover.controller;

import com.thoughtworks.MarsRover.domain.Plateau;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for PlateauController
 * Tests plateau creation and boundary validation
 *
 * @author marianesfg
 * @version 1.0
 */
@DisplayName("PlateauController Tests")
public class PlateauControllerTest {

    private PlateauController controller = new PlateauControllerImpl();

    @Test
    @DisplayName("Should create a plateau with valid dimensions")
    public void testCreatePlateau() {
        Plateau plateau = controller.createPlateau(5, 5);
        assertNotNull(plateau);
        assertEquals(5, plateau.getWidth());
        assertEquals(5, plateau.getHeight());
    }

    @Test
    @DisplayName("Should throw exception for negative width")
    public void testCreatePlateauWithNegativeWidth() {
        assertThrows(IllegalArgumentException.class, () -> {
            controller.createPlateau(-1, 5);
        });
    }

    @Test
    @DisplayName("Should throw exception for negative height")
    public void testCreatePlateauWithNegativeHeight() {
        assertThrows(IllegalArgumentException.class, () -> {
            controller.createPlateau(5, -1);
        });
    }

    @Test
    @DisplayName("Should check if position is inside plateau")
    public void testIsInsideTrue() {
        Plateau plateau = controller.createPlateau(5, 5);
        assertTrue(controller.isInside(plateau, 2, 3));
        assertTrue(controller.isInside(plateau, 0, 0));
        assertTrue(controller.isInside(plateau, 5, 5));
    }

    @Test
    @DisplayName("Should check if position is outside plateau")
    public void testIsInsideFalse() {
        Plateau plateau = controller.createPlateau(5, 5);
        assertFalse(controller.isInside(plateau, -1, 0));
        assertFalse(controller.isInside(plateau, 6, 5));
        assertFalse(controller.isInside(plateau, 5, 6));
    }
}

