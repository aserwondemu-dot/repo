/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the DayOfWeek class.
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

import org.junit.jupiter.api.Test;

public class DayOfWeekTestStudent {

    @Test
    void testSevenDaysInOrder() {
        DayOfWeek[] days = DayOfWeek.values();
        assertEquals(7, days.length);
        assertEquals(DayOfWeek.MONDAY, days[0]);
        assertEquals(DayOfWeek.SUNDAY, days[6]);
    }

    @Test
    void testWeekdayDiscounts() {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.0001);
    }

    @Test
    void testWeekendDiscounts() {
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.0001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.0001);
    }

    @Test
    void testValueOf() {
        assertEquals(DayOfWeek.FRIDAY, DayOfWeek.valueOf("FRIDAY"));
        assertThrows(IllegalArgumentException.class, () -> DayOfWeek.valueOf("FUNDAY"));
    }
}
