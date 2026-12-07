/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Dog class.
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

public class DogTestStudent {

    private Dog dog;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        dog = new Dog("Buddy", 5, "Labrador", "Brown");
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Buddy", dog.getName());
        assertEquals(5, dog.getAge());
        assertEquals("Labrador", dog.getSpecies());
        assertEquals("Brown", dog.getColor());
    }

    @Test
    void testAgeZeroBoundary() {
        Dog baby = new Dog("Baby", 0, "Labrador", "Brown");
        assertEquals(0, baby.getAge());
    }

    @Test
    void testIsAnAnimal() {
        Animal animal = dog;
        assertEquals("Buddy", animal.getName());
        assertEquals(5, animal.getAge());
    }

    @Test
    void testMove() {
        dog.move();
        assertTrue(output.toString().contains("Buddy the dog runs around the ring"));
    }

    @Test
    void testMakeSound() {
        dog.makeSound();
        assertTrue(output.toString().contains("Woof! Woof!"));
    }

    @Test
    void testEqualsSameObject() {
        assertEquals(dog, dog);
    }

    @Test
    void testEqualsSameFields() {
        Dog same = new Dog("Buddy", 5, "Labrador", "Brown");
        assertEquals(dog, same);
        assertEquals(dog.hashCode(), same.hashCode());
    }

    @Test
    void testNotEqualsDifferentName() {
        assertNotEquals(dog, new Dog("Other", 5, "Labrador", "Brown"));
    }

    @Test
    void testNotEqualsDifferentAge() {
        assertNotEquals(dog, new Dog("Buddy", 6, "Labrador", "Brown"));
    }

    @Test
    void testNotEqualsDifferentSpeciesOrColor() {
        assertNotEquals(dog, new Dog("Buddy", 5, "Other", "Brown"));
        assertNotEquals(dog, new Dog("Buddy", 5, "Labrador", "Other"));
    }

    @Test
    void testNotEqualsNullOrOtherClass() {
        assertNotEquals(null, dog);
        assertFalse(dog.equals(null));
        assertFalse(dog.equals(new Horse("Buddy", 5, "Labrador", "Brown")));
        assertFalse(dog.equals("Buddy"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Dog\nName: Buddy\nAge: 5\nSpecies: Labrador\nColor: Brown";
        assertEquals(expected, dog.toString());
    }

    @Test
    void testCloneIsEqualButNotSameObject() {
        Dog copy = dog.clone();
        assertNotSame(dog, copy);
        assertEquals(dog, copy);
        assertEquals(Dog.class, copy.getClass());
    }

    @Test
    void testCloneIsIndependent() {
        Dog copy = dog.clone();
        copy.color = "Black"; // changing the copy must not change the original
        assertEquals("Brown", dog.getColor());
        assertEquals("Black", copy.getColor());
        assertNotEquals(dog, copy);
    }

    @Test
    void testImplementsCloneable() {
        assertTrue(dog instanceof Cloneable);
    }
}
