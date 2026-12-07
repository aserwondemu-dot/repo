/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Arena class.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaTestStudent {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Red", 120.0, 80.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Red", arena.getColor());
        assertEquals(120.0, arena.getLength(), 0.001);
        assertEquals(80.0, arena.getWidth(), 0.001);
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    void testIsABuilding() {
        Building building = arena;
        assertEquals("Arena", building.getBuildingType());
    }

    @Test
    void testSetSize() {
        arena.setSize(200.0, 150.5);
        assertEquals(200.0, arena.getLength(), 0.001);
        assertEquals(150.5, arena.getWidth(), 0.001);
    }

    @Test
    void testSetSizeZeroBoundary() {
        arena.setSize(0.0, 0.0);
        assertEquals(0.0, arena.getLength(), 0.001);
        assertEquals(0.0, arena.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        arena.setColor("Purple");
        assertEquals("Purple", arena.getColor());
    }

    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Storage");
        assertEquals("Storage", arena.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Arena\nColor: Red\nLength: 120.00\nWidth: 80.00";
        assertEquals(expected, arena.toString());
    }

    @Test
    void testToStringAfterChanges() {
        arena.setColor("Gray");
        arena.setSize(30.0, 20.0);
        arena.setBuildingType("Storage");
        assertEquals("Building Type: Storage\nColor: Gray\nLength: 30.00\nWidth: 20.00", arena.toString());
    }
}
