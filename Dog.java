/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: A circus dog. Implements the Animal interface and Cloneable,
 *              so a Dog object can be copied with clone().
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the dog runs around the ring.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    /**
     * Returns the dog's species (breed).
     *
     * @return the species
     */
    public String getSpecies() {
        return species;
    }

    /**
     * Returns the dog's color.
     *
     * @return the color
     */
    public String getColor() {
        return color;
    }

    @Override
    public Dog clone() {
        try {
            // All fields are a primitive or an immutable String, so a shallow copy is enough
            return (Dog) super.clone();
        } catch (CloneNotSupportedException e) {
            // Cannot happen because Dog implements Cloneable
            throw new AssertionError("Dog should be cloneable", e);
        }
    }

    @Override
    public boolean equals(Object obj) {
        // Check for reference equality
        if (this == obj) {
            return true;
        }
        // Check for null or different class
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        // Compare fields for logical equality
        Dog other = (Dog) obj;
        return age == other.age
                && Objects.equals(name, other.name)
                && Objects.equals(species, other.species)
                && Objects.equals(color, other.color);
    }

    /**
     * Returns a hash code built from the same fields used by equals().
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    @Override
    public String toString() {
        return String.format("Animal Type: Dog\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }
}
