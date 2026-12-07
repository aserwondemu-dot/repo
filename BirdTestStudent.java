/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Bird class.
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

public class BirdTestStudent {

    private Bird bird;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Tweety", bird.getName());
        assertEquals(2, bird.getAge());
        assertEquals("Canary", bird.getSpecies());
        assertEquals("Yellow", bird.getColor());
    }

    @Test
    void testAgeZeroBoundary() {
        Bird baby = new Bird("Baby", 0, "Canary", "Yellow");
        assertEquals(0, baby.getAge());
    }

    @Test
    void testIsAnAnimal() {
        Animal animal = bird;
        assertEquals("Tweety", animal.getName());
        assertEquals(2, animal.getAge());
    }

    @Test
    void testMove() {
        bird.move();
        assertTrue(output.toString().contains("Tweety the bird flies over the crowd"));
    }

    @Test
    void testMakeSound() {
        bird.makeSound();
        assertTrue(output.toString().contains("Tweet! Tweet!"));
    }

    @Test
    void testEqualsSameObject() {
        assertEquals(bird, bird);
    }

    @Test
    void testEqualsSameFields() {
        Bird same = new Bird("Tweety", 2, "Canary", "Yellow");
        assertEquals(bird, same);
        assertEquals(bird.hashCode(), same.hashCode());
    }

    @Test
    void testNotEqualsDifferentName() {
        assertNotEquals(bird, new Bird("Other", 2, "Canary", "Yellow"));
    }

    @Test
    void testNotEqualsDifferentAge() {
        assertNotEquals(bird, new Bird("Tweety", 3, "Canary", "Yellow"));
    }

    @Test
    void testNotEqualsDifferentSpeciesOrColor() {
        assertNotEquals(bird, new Bird("Tweety", 2, "Other", "Yellow"));
        assertNotEquals(bird, new Bird("Tweety", 2, "Canary", "Other"));
    }

    @Test
    void testNotEqualsNullOrOtherClass() {
        assertNotEquals(null, bird);
        assertFalse(bird.equals(null));
        assertFalse(bird.equals(new Lion("Tweety", 2, "Canary", "Yellow")));
        assertFalse(bird.equals("Tweety"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Bird\nName: Tweety\nAge: 2\nSpecies: Canary\nColor: Yellow";
        assertEquals(expected, bird.toString());
    }
}
