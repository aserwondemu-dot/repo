/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: A circus acrobat (performer). Extends the abstract Person class
 *              and adds the performer's act/job.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

public class Acrobatic extends Person {
    private String job;

    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked); // name, age and years worked are stored by Person
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
                getName(), getAge(), getYearsWorked(), job);
    }

}
