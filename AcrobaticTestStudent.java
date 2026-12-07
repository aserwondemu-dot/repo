/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Acrobatic class.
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

public class AcrobaticTestStudent {

    private Acrobatic acrobatic;

    @BeforeEach
    void setUp() {
        acrobatic = new Acrobatic("Leo Park", 24, 6, "Tightrope Walker");
    }

    @Test
    void testConstructorAndInheritedGetters() {
        assertEquals("Leo Park", acrobatic.getName());
        assertEquals(24, acrobatic.getAge());
        assertEquals(6, acrobatic.getYearsWorked());
    }

    @Test
    void testGetJob() {
        assertEquals("Tightrope Walker", acrobatic.getJob());
    }

    @Test
    void testIsAPerson() {
        Person person = acrobatic;
        assertEquals("Leo Park", person.getName());
        assertTrue(person instanceof Acrobatic);
    }

    @Test
    void testZeroYearsWorkedBoundary() {
        Acrobatic newHire = new Acrobatic("New Hire", 18, 0, "Trainee");
        assertEquals(0, newHire.getYearsWorked());
        assertEquals("Name: New Hire\nAge: 18\nYears Worked: 0\nJob: Trainee", newHire.toString());
    }

    @Test
    void testToString() {
        String expected = "Name: Leo Park\nAge: 24\nYears Worked: 6\nJob: Tightrope Walker";
        assertEquals(expected, acrobatic.toString());
    }
}
