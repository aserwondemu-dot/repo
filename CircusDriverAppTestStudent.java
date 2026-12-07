/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the CircusDriverApp class.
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

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

public class CircusDriverAppTestStudent {

    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    // Runs main() with the given keyboard input and returns everything it printed
    private String runMain(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        CircusDriverApp.main(new String[0]);
        return output.toString();
    }

    @Test
    void testTicketPriceWeekdayChildLower() {
        // 10% day + 10% child + 0% seat = 20% off
        assertEquals(40.0, CircusDriverApp.calculateTicketPrice(50.0, 0.10, 0.10, 1), 0.001);
    }

    @Test
    void testTicketPriceWeekendAdultLower() {
        // no discounts at all
        assertEquals(50.0, CircusDriverApp.calculateTicketPrice(50.0, 0.0, 0.0, 1), 0.001);
    }

    @Test
    void testTicketPriceTLevelDoubles() {
        assertEquals(100.0, CircusDriverApp.calculateTicketPrice(50.0, 0.0, 0.0, 2), 0.001);
        // weekday student on T-level: 50 * 2 * (1 - 0.20) = 80
        assertEquals(80.0, CircusDriverApp.calculateTicketPrice(50.0, 0.10, 0.10, 2), 0.001);
    }

    @Test
    void testTicketPriceSeniorUpperWeekday() {
        // 10% day + 5% senior + 5% upper = 20% off
        assertEquals(40.0, CircusDriverApp.calculateTicketPrice(50.0, 0.10, 0.05, 3), 0.001);
    }

    @Test
    void testGenerateTicketSingleGroup() {
        // $40, Sunday, student, upper level, 3 tickets -> 40 * (1 - 0.15) * 3 = 102.00
        double total = CircusDriverApp.handleGenerateTicket(new Scanner("40\n7\n2\n3\n3\nn\n"));
        assertEquals(102.0, total, 0.001);
        assertTrue(output.toString().contains("Final Total Amount: $102.00"));
    }

    @Test
    void testGenerateTicketRecoversFromInvalidInput() {
        // bad price, bad day (9), bad customer (5), bad seat (7), bad y/n answer
        String input = "abc\n50\n9\n1\n5\n3\n7\n1\n1\nx\nn\n";
        double total = CircusDriverApp.handleGenerateTicket(new Scanner(input));
        assertEquals(45.0, total, 0.001); // Monday adult lower: 50 * 0.90
        String printed = output.toString();
        assertTrue(printed.contains("Invalid input. Please enter a number"));
        assertTrue(printed.contains("Invalid choice. Please select a valid day."));
        assertTrue(printed.contains("Invalid customer type. Please try again."));
        assertTrue(printed.contains("Invalid seat location. Please try again."));
        assertTrue(printed.contains("Please enter y or n."));
    }

    @Test
    void testMainInvalidMenuInputAndExit() {
        String printed = runMain("abc\n12\n11\n");
        assertTrue(printed.contains("Invalid input. Please enter a whole number."));
        assertTrue(printed.contains("Invalid option. Please choose again."));
        assertTrue(printed.contains("Goodbye!"));
        assertTrue(printed.contains("Programmed by: Aser Wondemu"));
    }

    @Test
    void testMainAddSortAndSearchAnimals() {
        String input = "1\n1\nBuddy\n5\nLabrador\nBrown\n"
                + "1\n3\nTweety\n2\nCanary\nYellow\n"
                + "8\n5\n10\ntweety\n11\n";
        String printed = runMain(input);
        assertTrue(printed.contains("Dog Buddy was added to the circus."));
        assertTrue(printed.contains("Buddy barks: Woof! Woof!"));
        assertTrue(printed.contains("Clone check: copy of Buddy equals the original: true, same object: false"));
        assertTrue(printed.contains("Tweety the bird flies over the crowd."));
        assertTrue(printed.indexOf("Name: Tweety") < printed.lastIndexOf("Name: Buddy"));
        assertTrue(printed.contains("Animal found:"));
    }

    @Test
    void testMainAddPersonAndBuilding() {
        String input = "2\n1\nJohn Brown\n35\n10\nOffice Manager\n"
                + "3\n1\nBlue\n100\n50\n6\n7\n11\n";
        String printed = runMain(input);
        assertTrue(printed.contains("Clerk John Brown was added to the circus."));
        assertTrue(printed.contains("Arena was added to the circus."));
        assertTrue(printed.contains("Job: Office Manager"));
        assertTrue(printed.contains("Building Type: Arena"));
    }

    @Test
    void testMainEndOfInputExitsCleanly() {
        String printed = runMain("5\n");
        assertTrue(printed.contains("No animals have been added yet."));
        assertTrue(printed.contains("Programmed by: Aser Wondemu"));
    }
}
