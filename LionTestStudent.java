/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Lion class.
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

public class LionTestStudent {

    private Lion lion;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        lion = new Lion("Simba", 6, "Panthera leo", "Golden");
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Simba", lion.getName());
        assertEquals(6, lion.getAge());
        assertEquals("Panthera leo", lion.getSpecies());
        assertEquals("Golden", lion.getColor());
    }

    @Test
    void testAgeZeroBoundary() {
        Lion baby = new Lion("Baby", 0, "Panthera leo", "Golden");
        assertEquals(0, baby.getAge());
    }

    @Test
    void testIsAnAnimal() {
        Animal animal = lion;
        assertEquals("Simba", animal.getName());
        assertEquals(6, animal.getAge());
    }

    @Test
    void testMove() {
        lion.move();
        assertTrue(output.toString().contains("Simba the lion prowls across the stage"));
    }

    @Test
    void testMakeSound() {
        lion.makeSound();
        assertTrue(output.toString().contains("ROAR!"));
    }

    @Test
    void testEqualsSameObject() {
        assertEquals(lion, lion);
    }

    @Test
    void testEqualsSameFields() {
        Lion same = new Lion("Simba", 6, "Panthera leo", "Golden");
        assertEquals(lion, same);
        assertEquals(lion.hashCode(), same.hashCode());
    }

    @Test
    void testNotEqualsDifferentName() {
        assertNotEquals(lion, new Lion("Other", 6, "Panthera leo", "Golden"));
    }

    @Test
    void testNotEqualsDifferentAge() {
        assertNotEquals(lion, new Lion("Simba", 7, "Panthera leo", "Golden"));
    }

    @Test
    void testNotEqualsDifferentSpeciesOrColor() {
        assertNotEquals(lion, new Lion("Simba", 6, "Other", "Golden"));
        assertNotEquals(lion, new Lion("Simba", 6, "Panthera leo", "Other"));
    }

    @Test
    void testNotEqualsNullOrOtherClass() {
        assertNotEquals(null, lion);
        assertFalse(lion.equals(null));
        assertFalse(lion.equals(new Bird("Simba", 6, "Panthera leo", "Golden")));
        assertFalse(lion.equals("Simba"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Lion\nName: Simba\nAge: 6\nSpecies: Panthera leo\nColor: Golden";
        assertEquals(expected, lion.toString());
    }
}
