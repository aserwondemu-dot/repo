/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Instructor-provided JUnit tests for Acrobatic (Student Code sections completed).
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AcrobaticJUnitTest {

    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Acrobatic
        Acrobatic acrobatic = new Acrobatic("Mike Bell", 30, 8, "Trapeze Artist");

        // Test inherited fields and getters
        assertEquals("Mike Bell", acrobatic.getName());
        assertEquals(30, acrobatic.getAge());
        assertEquals(8, acrobatic.getYearsWorked());
        assertEquals("Trapeze Artist", acrobatic.getJob());
    }

    @Test
    public void testToString() {
        Acrobatic acrobatic = new Acrobatic("Alice Brown", 35, 12, "Fire Breather");
        // Expected output 
        String expected = "Name: Alice Brown\nAge: 35\nYears Worked: 12\nJob: Fire Breather";
        assertEquals(expected, acrobatic.toString());
    }

}
