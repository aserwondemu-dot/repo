/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Grigoriy Grinberg
 * Description: Menu-driven console program for Bob's Circus. Lets the user add
 *              animals, persons and buildings, display/sort/search them, and
 *              generate ticket groups with day, customer-type and seat pricing.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Aser Wondemu
 */

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CircusDriverApp {

    /** Name printed at the end of the program output. */
    public static final String PROGRAMMER_NAME = "Aser Wondemu";

    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");

                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage() + " Please choose an option from 1 to 11.");
                        System.out.print("Choose an option: ");
                    }
                }


                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }

            } catch (NoSuchElementException e) {
                // No more input is available (for example, the input stream was closed)
                System.out.println("\nNo more input. Exiting Bob's Circus Management System.");
                exit = true;
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                e.printStackTrace();
            }

        }

        System.out.println("Programmed by: " + PROGRAMMER_NAME);
        scanner.close();
    }


    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Throw away the invalid input so the user can try again
            throw new CustomInputMismatchException("Invalid input. Please enter a whole number.");
        }
    }

    // handleAddAnimal()
    // Asks for the animal type and details, then adds the animal to the circus
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        System.out.println("\nSelect animal type:");
        System.out.println("1. Dog");
        System.out.println("2. Horse");
        System.out.println("3. Bird");
        System.out.println("4. Lion");
        int type = readIntInRange(scanner, "Enter your choice: ", 1, 4,
                "Invalid animal type. Please enter a number from 1 to 4.");

        String name = readNonEmptyLine(scanner, "Enter name: ");
        int age = readIntInRange(scanner, "Enter age: ", 0, 100,
                "Age must be between 0 and 100.");
        String species = readNonEmptyLine(scanner, "Enter species: ");
        String color = readNonEmptyLine(scanner, "Enter color: ");

        Animal animal;
        switch (type) {
            case 1:
                animal = new Dog(name, age, species, color);
                break;
            case 2:
                animal = new Horse(name, age, species, color);
                break;
            case 3:
                animal = new Bird(name, age, species, color);
                break;
            default:
                animal = new Lion(name, age, species, color);
                break;
        }

        circus.addAnimal(animal);
        System.out.println("\n" + animal.getClass().getSimpleName() + " " + name + " was added to the circus.");

        // Polymorphism: the same Animal calls run the version for the actual class
        animal.move();
        animal.makeSound();

        // Demonstrate Cloneable: make a copy of the dog and compare it to the original
        if (animal instanceof Dog) {
            Dog original = (Dog) animal;
            Dog copy = original.clone();
            System.out.println("Clone check: copy of " + copy.getName()
                    + " equals the original: " + copy.equals(original)
                    + ", same object: " + (copy == original));
        }
    }

    // handleAddPerson()
    // Asks for the person type and details, then adds the person to the circus
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        System.out.println("\nSelect person type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");
        int type = readIntInRange(scanner, "Enter your choice: ", 1, 2,
                "Invalid person type. Please enter 1 or 2.");

        String name = readNonEmptyLine(scanner, "Enter name: ");
        int age = readIntInRange(scanner, "Enter age: ", 16, 100,
                "Age must be between 16 and 100.");
        int yearsWorked = readIntInRange(scanner, "Enter years worked: ", 0, 84,
                "Years worked must be between 0 and 84.");
        String job = readNonEmptyLine(scanner, "Enter job: ");

        Person person;
        if (type == 1) {
            person = new Clerk(name, age, yearsWorked, job);
        } else {
            person = new Acrobatic(name, age, yearsWorked, job);
        }

        circus.addPerson(person);
        System.out.println("\n" + person.getClass().getSimpleName() + " " + name + " was added to the circus.");
    }

    // handleAddBuilding()
    // Asks for the building type and details, then adds the building to the circus
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        System.out.println("\nSelect building type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");
        int type = readIntInRange(scanner, "Enter your choice: ", 1, 2,
                "Invalid building type. Please enter 1 or 2.");

        String color = readNonEmptyLine(scanner, "Enter color: ");
        double length = readPositiveDouble(scanner, "Enter length: ");
        double width = readPositiveDouble(scanner, "Enter width: ");

        Building building;
        if (type == 1) {
            building = new Arena(color, length, width);
        } else {
            building = new TicketingOffice(color, length, width);
        }

        circus.addBuilding(building);
        System.out.println("\n" + building.getBuildingType() + " was added to the circus.");
    }

    /**
     * Calculates the price of one ticket. The day, customer and seat discounts
     * are added together and taken off the base price; a T-level seat doubles
     * the price before the discounts are applied.
     *
     * @param basePrice        the regular ticket price
     * @param dayDiscount      the discount for the day (0.10 = 10%)
     * @param customerDiscount the discount for the customer type
     * @param seatLocation     1 = Lower level, 2 = T-level, 3 = Upper level
     * @return the price of one ticket
     */
    public static double calculateTicketPrice(double basePrice, double dayDiscount,
                                              double customerDiscount, int seatLocation) {
        double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
        double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;
        double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
        return basePrice * seatMultiplier * (1 - totalDiscount);
    }

    /**
     * Runs the ticket-generation process: asks for the base price, then for
     * one or more ticket groups, and prints the itemized details and the total.
     *
     * @param scanner the scanner to read the user's answers from
     * @return the final total amount for all ticket groups
     */
    static double handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;
        int groupNumber = 0;

        basePrice = readPositiveDouble(scanner, "\nEnter ticket base price: ");

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            int dayChoice = readIntInRange(scanner, "\nEnter your choice: ", 1, DayOfWeek.values().length,
                    "Invalid choice. Please select a valid day.");

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            int customerType = readIntInRange(scanner, "\nEnter your choice: ", 1, 4,
                    "Invalid customer type. Please try again.");

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                default:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            int seatLocation = readIntInRange(scanner, "\nEnter your choice: ", 1, 3,
                    "Invalid seat location. Please try again.");

            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;
            String seatName = (seatLocation == 1) ? "Lower level"
                    : (seatLocation == 2) ? "T-level (double price)" : "Upper level";

            int numberOfTickets = readIntInRange(scanner, "Enter number of tickets: ", 1, 100,
                    "Number of tickets must be between 1 and 100.");

            // Calculate discounts and total price for this batch of tickets
            double pricePerTicket = calculateTicketPrice(basePrice, dayDiscount, customerDiscount, seatLocation);
            double batchTotal = pricePerTicket * numberOfTickets;
            double totalDiscount = dayDiscount + customerDiscount + seatDiscount;

            // Add to total amount
            totalAmount += batchTotal;
            groupNumber++;

            // Append details of this batch to the ticket details
            ticketDetails.append(String.format("Group %d: %d %s ticket(s) on %s, %s - Amount: $%.2f%n",
                    groupNumber, numberOfTickets, customerTypeName, selectedDay, seatName, batchTotal));

            // Append details of this batch to the ticket details
            ticketDetails.append(String.format(
                    "    Discounts: day %.0f%%, %s %.0f%%, seat %.0f%% (total %.0f%%) - Price per ticket: $%.2f%n%n",
                    dayDiscount * 100, customerTypeName, customerDiscount * 100, seatDiscount * 100,
                    totalDiscount * 100, pricePerTicket));

            // Ask user to add more tickets
            String response = "";
            while (!response.equals("y") && !response.equals("n")) {
                System.out.print("\nDo you want to add more tickets? (y/n): ");
                response = scanner.nextLine().trim().toLowerCase();
                if (!response.equals("y") && !response.equals("n")) {
                    System.out.println("Please enter y or n.");
                }
            }
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.print(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
        return totalAmount;
    }

    // Prints the prompt and reads a whole number between min and max.
    // Uses validateInput, so text input is caught as a CustomInputMismatchException
    // and the user is asked again instead of the program crashing.
    private static int readIntInRange(Scanner scanner, String prompt, int min, int max, String rangeMessage) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = validateInput(scanner);
                scanner.nextLine(); // Consume the rest of the line
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println(rangeMessage);
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Prints the prompt and reads a number greater than 0, asking again if the input is invalid
    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Consume the rest of the line
                if (value > 0) {
                    return value;
                }
                System.out.println("The value must be greater than 0.");
            } catch (InputMismatchException e) {
                scanner.nextLine(); // Throw away the invalid input
                System.out.println("Invalid input. Please enter a number such as 25.50.");
            }
        }
    }

    // Prints the prompt and reads a line of text that is not blank
    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be blank.");
        }
    }

}
