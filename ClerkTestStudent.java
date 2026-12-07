/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Clerk class.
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

public class ClerkTestStudent {

    private Clerk clerk;

    @BeforeEach
    void setUp() {
        clerk = new Clerk("Jane Doe", 28, 4, "Ticket Seller");
    }

    @Test
    void testConstructorAndInheritedGetters() {
        assertEquals("Jane Doe", clerk.getName());
        assertEquals(28, clerk.getAge());
        assertEquals(4, clerk.getYearsWorked());
    }

    @Test
    void testGetJob() {
        assertEquals("Ticket Seller", clerk.getJob());
    }

    @Test
    void testIsAPerson() {
        Person person = clerk;
        assertEquals("Jane Doe", person.getName());
        assertTrue(person instanceof Clerk);
    }

    @Test
    void testZeroYearsWorkedBoundary() {
        Clerk newHire = new Clerk("New Hire", 18, 0, "Trainee");
        assertEquals(0, newHire.getYearsWorked());
        assertEquals("Name: New Hire\nAge: 18\nYears Worked: 0\nJob: Trainee", newHire.toString());
    }

    @Test
    void testToString() {
        String expected = "Name: Jane Doe\nAge: 28\nYears Worked: 4\nJob: Ticket Seller";
        assertEquals(expected, clerk.toString());
    }
}
