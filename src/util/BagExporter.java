package src.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import src.model.EmergencyBag;
import src.model.Person;
import src.model.Item;  

/*
* BagExporter class handles exporting the contents of an EmergencyBag to a text file.
*/
public class BagExporter {
    // Exports the bag summary to a specified file.
    public static void exportBagSummary(String filename, List<Person> persons, EmergencyBag bag) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Emergency Bag Summary for " + persons.toString() + "\n");
            writer.write("--------------------------------------------------\n");
            List<Item> items = bag.getItems();
            for (Item item : items) {
                writer.write(item.toString() + "\n");
            }
            writer.write("--------------------------------------------------\n");
            writer.write(String.format("Total Weight: %.2f kg\n", bag.getCurrentWeight()));
            writer.write(String.format("Max Capacity: %.2f kg\n", bag.getMaxCapacity()));
            writer.write(String.format("Remaining Capacity: %.2f kg\n", bag.getRemainingCapacity()));
        } catch (IOException e) {
            System.err.println("Error exporting bag summary: " + e.getMessage());
        }
    }
}