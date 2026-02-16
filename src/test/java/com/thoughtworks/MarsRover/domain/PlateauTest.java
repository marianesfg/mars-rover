package com.thoughtworks.MarsRover.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for Plateau domain class
 * Tests the boundary checking and coordinate retrieval functionality
 *
 * @author marianesfg
 * @version 1.0
 */
@DisplayName("Plateau Tests")
public class PlateauTest {

    @Test
    @DisplayName("Should create a plateau with valid dimensions")
    public void testCreatePlateau() {
        Plateau plateau = new Plateau(5, 5);
        assertEquals(5, plateau.getWidth());
        assertEquals(5, plateau.getHeight());
    }

    @Test
    @DisplayName("Should return true for coordinates within bounds")
    public void testIsWithinBoundsInside() {
        Plateau plateau = new Plateau(5, 5);
        assertTrue(plateau.isWithinBounds(3, 3));
        assertTrue(plateau.isWithinBounds(0, 0));
        assertTrue(plateau.isWithinBounds(5, 5));
    }

    @Test
    @DisplayName("Should return false for coordinates outside bounds")
    public void testIsWithinBoundsOutside() {
        Plateau plateau = new Plateau(5, 5);
        assertFalse(plateau.isWithinBounds(-1, 0));
        assertFalse(plateau.isWithinBounds(0, -1));
        assertFalse(plateau.isWithinBounds(6, 5));
        assertFalse(plateau.isWithinBounds(5, 6));
    }

    @Test
    @DisplayName("Should handle zero-sized plateau")
    public void testZeroSizedPlateau() {
        Plateau plateau = new Plateau(0, 0);
        assertTrue(plateau.isWithinBounds(0, 0));
        assertFalse(plateau.isWithinBounds(1, 0));
        assertFalse(plateau.isWithinBounds(0, 1));
    }
}

