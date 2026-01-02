package src;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import src.util.ItemLoader;
import src.util.BagExporter;
import src.enums.RiskLevel;
import src.model.Adult;
import src.model.Baby;
import src.model.ChronicPatient;
import src.model.Elderly;
import src.model.EmergencyBag;
import src.model.Item;
import src.model.OverweightBagException;
import src.model.Person;

/*
 * Main class for the Smart Earthquake Emergency Bag Assistant application.
*/
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = readIntInput("Your choice: ");
            
            switch (choice) {
                case 1:
                    createEmergencyBag();
                    break;
                case 2:
                    addNewItemToCategory();
                    break;
                case 0:
                    System.out.println("\nThank you for using Smart Earthquake Emergency Bag Assistant!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    // Displays the main menu options.
    private static void displayMainMenu() {
        System.out.println("\n=== SMART EARTHQUAKE EMERGENCY BAG ASSISTANT ===");
        System.out.println("1 - Create New Earthquake Bag");
        System.out.println("2 - Add New Item to Category");
        System.out.println("0 - Exit");
    }
    
    // Handles the creation of a new emergency bag.
    private static void createEmergencyBag() {
        try {
            // Get number of family members
            System.out.print("\nHow many family members are there? ");
            int numMembers = readIntInput("");
            
            if (numMembers <= 0) {
                System.out.println("Invalid number of family members.");
                return;
            }
            
            // Create list of family members
            List<Person> family = new ArrayList<>();
            for (int i = 1; i <= numMembers; i++) {
                System.out.print("\n" + i + ". person's name: ");
                String name = scanner.nextLine().trim();
                
                System.out.print("Select category: 1-Adult 2-Elderly 3-Baby 4-Chronic Patient ");
                int category = readIntInput("");
                
                Person person = createPerson(name, category);
                if (person != null) {
                    family.add(person);
                } else {
                    System.out.println("Invalid category. Skipping this person.");
                    i--; // Retry this person
                }
            }
            
            // Get risk level
            System.out.print("\nRisk level: 1-HIGH 2-MEDIUM 3-LOW ");
            int riskChoice = readIntInput("");
            RiskLevel riskLevel = getRiskLevel(riskChoice);
            
            if (riskLevel == null) {
                System.out.println("Invalid risk level.");
                return;
            }
            
            // Get bag capacity
            System.out.print("Bag capacity (kg): ");
            double capacity = readDoubleInput("");
            
            if (capacity <= 0) {
                System.out.println("Invalid capacity.");
                return;
            }
            
            // Create emergency bag and load items
            EmergencyBag bag = new EmergencyBag(capacity);
            
            // Load base items for the risk level
            try {
                List<Item> baseItems = ItemLoader.loadBaseItems(riskLevel);
                for (Item item : baseItems) {
                    try {
                        bag.addItem(item);
                    } catch (OverweightBagException e) {
                        System.out.println("Warning: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                System.err.println("Error loading base items: " + e.getMessage());
            }
            
            // Load personalized items for each family member
            for (Person person : family) {
                try {
                    List<Item> personalItems = ItemLoader.loadItems(person.getItemsFileName());
                    for (Item item : personalItems) {
                        try {
                            bag.addItem(item);
                        } catch (OverweightBagException e) {
                            System.out.println("Warning: " + e.getMessage());
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Error loading items for " + person.getName() + ": " + e.getMessage());
                }
            }
            
            // Display bag summary
            displayBagSummary(family, bag);
            BagExporter.exportBagSummary("bag_summary.txt", family, bag);
            System.out.println("Bag file exported to 'bag_summary.txt'.");

            
            System.out.print("\nPress Enter to return to the menu...");
            scanner.nextLine();
            
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
    
    // Creates a Person object based on category.
    private static Person createPerson(String name, int category) {
        switch (category) {
            case 1:
                return new Adult(name);
            case 2:
                return new Elderly(name);
            case 3:
                return new Baby(name);
            case 4:
                return new ChronicPatient(name);
            default:
                return null;
        }
    }
    
    // Maps user choice to RiskLevel enum.
    private static RiskLevel getRiskLevel(int choice) {
        switch (choice) {
            case 1:
                return RiskLevel.HIGH;
            case 2:
                return RiskLevel.MEDIUM;
            case 3:
                return RiskLevel.LOW;
            default:
                return null;
        }
    }
    
    // Displays a summary of the bag contents and status.
    private static void displayBagSummary(List<Person> family, EmergencyBag bag) {
        System.out.println("\n==== BAG SUMMARY ====");
        
        // Display family members
        System.out.println("\nFamily members:");
        for (Person person : family) {
            System.out.println("- " + person);
        }
        
        // Display items
        System.out.println("\nItems:");
        List<Item> items = bag.getItems();
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.printf("%d. %s\t%.2f kg%n", i + 1, item.getName(), item.getWeight());
        }
        
        // Display weight information
        System.out.printf("%nTotal Weight: %.2f kg%n", bag.getCurrentWeight());
        System.out.printf("Maximum Capacity: %.2f kg%n", bag.getMaxCapacity());
        
        // Display status
        if (bag.isWithinLimit()) {
            System.out.println("Status: ✓ Within limit");
        } else {
            System.out.println("Status: ✗ Exceeds limit");
        }
    }
    
    // Handles adding a new item to a category file.
    private static void addNewItemToCategory() {
        System.out.println("\nSelect category:");
        System.out.println("1 - Adult");
        System.out.println("2 - Baby");
        System.out.println("3 - Elderly");
        System.out.println("4 - Chronic Patient");
        System.out.print("Your choice: ");
        
        int choice = readIntInput("");
        String filename = getCategoryFileName(choice);
        
        if (filename == null) {
            System.out.println("Invalid category.");
            return;
        }
        
        System.out.print("Item name: ");
        String itemName = scanner.nextLine().trim();
        
        System.out.print("Weight (e.g., 0.5): ");
        double weight = readDoubleInput("");
        
        if (weight <= 0) {
            System.out.println("Invalid weight.");
            return;
        }
        
        try {
            ItemLoader.appendItemToFile(filename, itemName, weight);
            System.out.println("Item appended to file.");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
    
    // Maps user choice to category file name.
    private static String getCategoryFileName(int choice) {
        switch (choice) {
            case 1:
                return "resources/adult_items.txt";
            case 2:
                return "resources/baby_items.txt";
            case 3:
                return "resources/elderly_items.txt";
            case 4:
                return "resources/chronic_items.txt";
            default:
                return null;
        }
    }
    
    // Reads an integer input from the user with error handling.
    private static int readIntInput(String prompt) {
        while (true) {
            try {
                if (!prompt.isEmpty()) {
                    System.out.print(prompt);
                }
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    // Reads a double input from the user with error handling.
    private static double readDoubleInput(String prompt) {
        while (true) {
            try {
                if (!prompt.isEmpty()) {
                    System.out.print(prompt);
                }
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}
