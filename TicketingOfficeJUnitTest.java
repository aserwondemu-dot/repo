/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Instructor-provided JUnit tests for TicketingOffice (Student Code sections completed).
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

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Green", 20.0, 15.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Green", office.getColor());
        assertEquals(20.0, office.getLength(), 0.001);
        assertEquals(15.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }
	
    @Test
    void testSetSize() {
        office.setSize(25.0, 18.5);
        assertEquals(25.0, office.getLength(), 0.001);
        assertEquals(18.5, office.getWidth(), 0.001);
    }
	
	@Test
    void testSetColor() {
        office.setColor("Yellow");
        assertEquals("Yellow", office.getColor());
    }

    @Test
    void testSetBuildingType() {
        office.setBuildingType("Box Office");
        assertEquals("Box Office", office.getBuildingType());
    }
     
    @Test
    void testToString() {
        String expected = "Building Type: Ticketing Office\nColor: Green\nLength: 20.00\nWidth: 15.00";
        assertEquals(expected, office.toString());
    }
	
}
