/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: A circus horse. Implements the Animal interface.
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

public class Horse implements Animal {
    //instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the horse gallops around the arena.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " neighs: Neigh!");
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
     * Returns the horse's species.
     *
     * @return the species
     */
    public String getSpecies() {
        return species;
    }

    /**
     * Returns the horse's color.
     *
     * @return the color
     */
    public String getColor() {
        return color;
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
        Horse other = (Horse) obj;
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
        return String.format("Animal Type: Horse\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }
}
