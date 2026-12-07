/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Instructor-provided JUnit tests for the Circus data manager and the CircusDriverApp ticketing (Student Code sections completed).
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        circus = new Circus();
        // Capture console output so display methods can be checked
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.displayAllAnimals();
        String printed = output.toString();
        assertTrue(printed.contains("Name: Shila"));
        assertTrue(printed.contains("Name: Simba"));
        assertTrue(printed.indexOf("Shila") < printed.indexOf("Simba"));
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown"));
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals(2, animals.get(0).getAge());
        assertEquals(4, animals.get(1).getAge());
        assertEquals(6, animals.get(2).getAge());
    }

    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Buddy", animals.get(0).getName());
        assertEquals("Simba", animals.get(1).getName());
        assertEquals("Tweety", animals.get(2).getName());
    }

    @Test
    void testSearchAnimalByName() {
        Horse horse = new Horse("Spirit", 4, "Mustang", "Brown");
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.addAnimal(horse);
        assertEquals(horse, circus.searchAnimalByName("Spirit"));
        assertNull(circus.searchAnimalByName("Dumbo"));
        assertTrue(output.toString().contains("not found"));
    }

    @Test
    void testAddAndDisplayTickets() {
        // Group 1: $50, Monday, child, lower level, 2 tickets -> 50 * (1 - 0.20) * 2 = 80.00
        // Group 2: $50, Saturday, adult, T-level, 1 ticket   -> 50 * 2 * 1       = 100.00
        String input = "50\n1\n1\n1\n2\ny\n6\n3\n2\n1\nn\n";
        double total = CircusDriverApp.handleGenerateTicket(new Scanner(input));
        assertEquals(180.0, total, 0.001);
        String printed = output.toString();
        assertTrue(printed.contains("Regular ticket price: $50.00"));
        assertTrue(printed.contains("2 child ticket(s) on MONDAY"));
        assertTrue(printed.contains("1 adult ticket(s) on SATURDAY"));
        assertTrue(printed.contains("Final Total Amount: $180.00"));
    }

}
