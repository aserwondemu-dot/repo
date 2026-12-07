/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Circus class.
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
import java.util.List;

public class CircusTestStudent {

    private Circus circus;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void setUp() {
        circus = new Circus();
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testConstructorStartsEmpty() {
        assertTrue(circus.getAnimals().isEmpty());
        assertTrue(circus.getPersons().isEmpty());
        assertTrue(circus.getBuildings().isEmpty());
    }

    @Test
    void testAddAnimalOfEachType() {
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        List<Animal> animals = circus.getAnimals();
        assertEquals(4, animals.size());
        assertTrue(animals.get(3) instanceof Lion);
    }

    @Test
    void testAddNullIsIgnored() {
        circus.addAnimal(null);
        circus.addPerson(null);
        circus.addBuilding(null);
        assertEquals(0, circus.getAnimals().size());
        assertEquals(0, circus.getPersons().size());
        assertEquals(0, circus.getBuildings().size());
    }

    @Test
    void testAddAndDisplayPersons() {
        circus.addPerson(new Clerk("John Brown", 35, 10, "Office Manager"));
        circus.addPerson(new Acrobatic("Alice Brown", 35, 12, "Fire Breather"));
        assertEquals(2, circus.getPersons().size());
        circus.displayAllPersons();
        String printed = output.toString();
        assertTrue(printed.contains("Job: Office Manager"));
        assertTrue(printed.contains("Job: Fire Breather"));
    }

    @Test
    void testAddAndDisplayBuildings() {
        circus.addBuilding(new Arena("Blue", 100.0, 50.0));
        circus.addBuilding(new TicketingOffice("Green", 20.0, 15.0));
        assertEquals(2, circus.getBuildings().size());
        circus.displayAllBuildings();
        String printed = output.toString();
        assertTrue(printed.contains("Building Type: Arena"));
        assertTrue(printed.contains("Building Type: Ticketing Office"));
    }

    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown"));
        circus.displayAllAnimals();
        assertTrue(output.toString().contains("Animal Type: Horse"));
    }

    @Test
    void testDisplayEmptyLists() {
        circus.displayAllAnimals();
        circus.displayAllPersons();
        circus.displayAllBuildings();
        String printed = output.toString();
        assertTrue(printed.contains("No animals have been added yet."));
        assertTrue(printed.contains("No persons have been added yet."));
        assertTrue(printed.contains("No buildings have been added yet."));
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown"));
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Tweety", animals.get(0).getName());
        assertEquals("Spirit", animals.get(1).getName());
        assertEquals("Buddy", animals.get(2).getName());
        assertEquals("Simba", animals.get(3).getName());
    }

    @Test
    void testSortAnimalsByAgeWithTies() {
        circus.addAnimal(new Dog("Rex", 3, "Boxer", "Tan"));
        circus.addAnimal(new Bird("Polly", 1, "Parrot", "Green"));
        circus.addAnimal(new Horse("Blaze", 3, "Arabian", "White"));
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.get(0).getAge());
        assertEquals(3, animals.get(1).getAge());
        assertEquals(3, animals.get(2).getAge());
    }

    @Test
    void testSortEmptyAndSingleList() {
        circus.sortAnimalsByAge();
        circus.sortAnimalsByName();
        assertTrue(circus.getAnimals().isEmpty());
        circus.addAnimal(new Dog("Solo", 1, "Pug", "Black"));
        circus.sortAnimalsByName();
        assertEquals("Solo", circus.getAnimals().get(0).getName());
    }

    @Test
    void testSortAnimalsByNameIgnoresCase() {
        circus.addAnimal(new Lion("simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.addAnimal(new Bird("ace", 2, "Canary", "Yellow"));
        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("ace", animals.get(0).getName());
        assertEquals("Buddy", animals.get(1).getName());
        assertEquals("simba", animals.get(2).getName());
    }

    @Test
    void testSearchAnimalByNameFound() {
        Lion lion = new Lion("Simba", 6, "Panthera leo", "Golden");
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.addAnimal(lion);
        assertSame(lion, circus.searchAnimalByName("Simba"));
        assertTrue(output.toString().contains("Animal found:"));
    }

    @Test
    void testSearchAnimalByNameIgnoresCaseAndSpaces() {
        Dog dog = new Dog("Buddy", 5, "Labrador", "Brown");
        circus.addAnimal(dog);
        assertSame(dog, circus.searchAnimalByName("  buDDy "));
    }

    @Test
    void testSearchAnimalByNameNotFound() {
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        assertNull(circus.searchAnimalByName("Dumbo"));
        assertNull(circus.searchAnimalByName(null));
        assertTrue(output.toString().contains("not found"));
    }

    @Test
    void testSearchEmptyCircus() {
        assertNull(circus.searchAnimalByName("Buddy"));
    }
}
