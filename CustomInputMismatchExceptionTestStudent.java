/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the CustomInputMismatchException class.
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

import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;

public class CustomInputMismatchExceptionTestStudent {

    @Test
    void testDefaultMessage() {
        CustomInputMismatchException e = new CustomInputMismatchException();
        assertEquals(CustomInputMismatchException.DEFAULT_MESSAGE, e.getMessage());
    }

    @Test
    void testCustomMessage() {
        CustomInputMismatchException e = new CustomInputMismatchException("Please enter 1-11.");
        assertEquals("Please enter 1-11.", e.getMessage());
    }

    @Test
    void testIsAnInputMismatchException() {
        assertTrue(new CustomInputMismatchException() instanceof InputMismatchException);
    }

    @Test
    void testCanBeThrownAndCaught() {
        CustomInputMismatchException caught = assertThrows(CustomInputMismatchException.class, () -> {
            throw new CustomInputMismatchException("bad input");
        });
        assertEquals("bad input", caught.getMessage());
    }
}
