/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Custom exception thrown by the driver when the user types
 *              something that is not a whole number at a numeric prompt.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import java.util.InputMismatchException;

// Custom exception class for input mismatches
public class CustomInputMismatchException extends InputMismatchException {

    private static final long serialVersionUID = 1L;

    /** Default message used when no message is given. */
    public static final String DEFAULT_MESSAGE = "Invalid input. Please enter a whole number.";

    /**
     * Creates the exception with the default message.
     */
    public CustomInputMismatchException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Creates the exception with a custom message.
     *
     * @param message the message to show the user
     */
    public CustomInputMismatchException(String message) {
        super(message);
    }
}
