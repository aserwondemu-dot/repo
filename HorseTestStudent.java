/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Horse class.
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

public class HorseTestStudent {

    private Horse horse;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        horse = new Horse("Spirit", 4, "Mustang", "Brown");
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Spirit", horse.getName());
        assertEquals(4, horse.getAge());
        assertEquals("Mustang", horse.getSpecies());
        assertEquals("Brown", horse.getColor());
    }

    @Test
    void testAgeZeroBoundary() {
        Horse baby = new Horse("Baby", 0, "Mustang", "Brown");
        assertEquals(0, baby.getAge());
    }

    @Test
    void testIsAnAnimal() {
        Animal animal = horse;
        assertEquals("Spirit", animal.getName());
        assertEquals(4, animal.getAge());
    }

    @Test
    void testMove() {
        horse.move();
        assertTrue(output.toString().contains("Spirit the horse gallops around the arena"));
    }

    @Test
    void testMakeSound() {
        horse.makeSound();
        assertTrue(output.toString().contains("Neigh!"));
    }

    @Test
    void testEqualsSameObject() {
        assertEquals(horse, horse);
    }

    @Test
    void testEqualsSameFields() {
        Horse same = new Horse("Spirit", 4, "Mustang", "Brown");
        assertEquals(horse, same);
        assertEquals(horse.hashCode(), same.hashCode());
    }

    @Test
    void testNotEqualsDifferentName() {
        assertNotEquals(horse, new Horse("Other", 4, "Mustang", "Brown"));
    }

    @Test
    void testNotEqualsDifferentAge() {
        assertNotEquals(horse, new Horse("Spirit", 5, "Mustang", "Brown"));
    }

    @Test
    void testNotEqualsDifferentSpeciesOrColor() {
        assertNotEquals(horse, new Horse("Spirit", 4, "Other", "Brown"));
        assertNotEquals(horse, new Horse("Spirit", 4, "Mustang", "Other"));
    }

    @Test
    void testNotEqualsNullOrOtherClass() {
        assertNotEquals(null, horse);
        assertFalse(horse.equals(null));
        assertFalse(horse.equals(new Dog("Spirit", 4, "Mustang", "Brown")));
        assertFalse(horse.equals("Spirit"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Horse\nName: Spirit\nAge: 4\nSpecies: Mustang\nColor: Brown";
        assertEquals(expected, horse.toString());
    }
}
