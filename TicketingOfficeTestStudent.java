/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the TicketingOffice class.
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

public class TicketingOfficeTestStudent {

    private TicketingOffice ticketingOffice;

    @BeforeEach
    void setUp() {
        ticketingOffice = new TicketingOffice("White", 12.5, 10.0);
    }

    @Test
    void testConstructor() {
        assertEquals("White", ticketingOffice.getColor());
        assertEquals(12.5, ticketingOffice.getLength(), 0.001);
        assertEquals(10.0, ticketingOffice.getWidth(), 0.001);
        assertEquals("Ticketing Office", ticketingOffice.getBuildingType());
    }

    @Test
    void testIsABuilding() {
        Building building = ticketingOffice;
        assertEquals("Ticketing Office", building.getBuildingType());
    }

    @Test
    void testSetSize() {
        ticketingOffice.setSize(200.0, 150.5);
        assertEquals(200.0, ticketingOffice.getLength(), 0.001);
        assertEquals(150.5, ticketingOffice.getWidth(), 0.001);
    }

    @Test
    void testSetSizeZeroBoundary() {
        ticketingOffice.setSize(0.0, 0.0);
        assertEquals(0.0, ticketingOffice.getLength(), 0.001);
        assertEquals(0.0, ticketingOffice.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        ticketingOffice.setColor("Purple");
        assertEquals("Purple", ticketingOffice.getColor());
    }

    @Test
    void testSetBuildingType() {
        ticketingOffice.setBuildingType("Storage");
        assertEquals("Storage", ticketingOffice.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Ticketing Office\nColor: White\nLength: 12.50\nWidth: 10.00";
        assertEquals(expected, ticketingOffice.toString());
    }

    @Test
    void testToStringAfterChanges() {
        ticketingOffice.setColor("Gray");
        ticketingOffice.setSize(30.0, 20.0);
        ticketingOffice.setBuildingType("Storage");
        assertEquals("Building Type: Storage\nColor: Gray\nLength: 30.00\nWidth: 20.00", ticketingOffice.toString());
    }
}
