/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Data manager for Bob's Circus. Keeps typed ArrayLists of
 *              animals, persons and buildings, displays them, sorts the
 *              animals with selection sort and searches animals by name.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    // Add building
    /**
     * Adds a building to the circus. A null building is ignored.
     *
     * @param building the building to add
     */
    public void addBuilding(Building building) {
        if (building != null) {
            buildings.add(building);
        }
    }

    // Display building
    /**
     * Prints every building using its toString() method.
     */
    public void displayAllBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings have been added yet.");
            return;
        }
        for (Building building : buildings) {
            System.out.println(building);
            System.out.println();
        }
    }

    // Add person
    /**
     * Adds a person (clerk or acrobat) to the circus. A null person is ignored.
     *
     * @param person the person to add
     */
    public void addPerson(Person person) {
        if (person != null) {
            persons.add(person);
        }
    }

    // Display person
    /**
     * Prints every person using its toString() method.
     */
    public void displayAllPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons have been added yet.");
            return;
        }
        for (Person person : persons) {
            System.out.println(person);
            System.out.println();
        }
    }

    // Add animal
    /**
     * Adds an animal to the circus. A null animal is ignored.
     *
     * @param animal the animal to add
     */
    public void addAnimal(Animal animal) {
        if (animal != null) {
            animals.add(animal);
        }
    }

    // Display animal using toString() method
    /**
     * Prints every animal using its toString() method.
     */
    public void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals have been added yet.");
            return;
        }
        for (Animal animal : animals) {
            System.out.println(animal);
            System.out.println();
        }
    }

    // Selection sort to sort animals by age
    /**
     * Sorts the animals from youngest to oldest using selection sort.
     */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            // Find the youngest animal in the unsorted part of the list
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // Selection sort to sort animals by name
    /**
     * Sorts the animals alphabetically by name (ignoring case) using selection sort.
     */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            // Find the name that comes first alphabetically in the unsorted part
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(minIndex).getName()) < 0) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // Search for an animal by name
    /**
     * Searches the animals for the given name (ignoring case) with a sequential
     * search, and prints the animal if found or a message if not.
     *
     * @param name the name to look for
     * @return the first animal with that name, or null if none is found
     */
    public Animal searchAnimalByName(String name) {
        if (name != null) {
            String target = name.trim();
            for (Animal animal : animals) {
                if (animal.getName().equalsIgnoreCase(target)) {
                    System.out.println("Animal found:");
                    System.out.println(animal);
                    return animal;
                }
            }
        }
        System.out.println("Animal with name \"" + name + "\" not found.");
        return null;
    }

    /**
     * Returns the list of animals.
     *
     * @return the animals list
     */
    public List<Animal> getAnimals() {
        return animals;
    }

    /**
     * Returns the list of persons.
     *
     * @return the persons list
     */
    public List<Person> getPersons() {
        return persons;
    }

    /**
     * Returns the list of buildings.
     *
     * @return the buildings list
     */
    public List<Building> getBuildings() {
        return buildings;
    }

    // Helper for the selection sorts: swaps two animals in the list
    private void swap(int first, int second) {
        if (first != second) {
            Animal temp = animals.get(first);
            animals.set(first, animals.get(second));
            animals.set(second, temp);
        }
    }

}
