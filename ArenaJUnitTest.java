/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Instructor-provided JUnit tests for Arena (Student Code sections completed).
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        arena.setSize(120.5, 60.25);
        assertEquals(120.5, arena.getLength(), 0.001, "Length was not updated.");
        assertEquals(60.25, arena.getWidth(), 0.001, "Width was not updated.");
    }

    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor(), "Color was not updated.");
    }

    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType(), "Building type was not updated.");
    }
      
    @Test
    void testToString() {
        String expected = "Building Type: Arena\nColor: Blue\nLength: 100.00\nWidth: 50.00";
        assertEquals(expected, arena.toString());
    }
    
    
}
