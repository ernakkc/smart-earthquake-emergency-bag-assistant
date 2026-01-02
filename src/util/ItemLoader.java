package src.util;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

import src.enums.RiskLevel;
import src.model.Item;

/*
* ItemLoader class for loading items from files based on risk levels and appending new items.
*/
public class ItemLoader {
    
    // Loads items from a specified file.
    public static List<Item> loadItems(String filename) throws IOException {
        List<Item> items = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                // Parse the line: ItemName;weight
                String[] parts = line.split(";");
                if (parts.length == 2) {
                    try {
                        String itemName = parts[0].trim();
                        double weight = Double.parseDouble(parts[1].trim());
                        items.add(new Item(itemName, weight));
                    } catch (NumberFormatException e) {
                        System.err.println("Warning: Invalid weight format in line: " + line);
                    }
                } else {
                    System.err.println("Warning: Invalid format in line: " + line);
                }
            }
        }
        
        return items;
    }
    
    // Loads base items based on risk level.
    public static List<Item> loadBaseItems(RiskLevel riskLevel) throws IOException {
        String filename;
        
        switch (riskLevel) {
            case HIGH:
                filename = "resources/base_items_high.txt";
                break;
            case MEDIUM:
                filename = "resources/base_items_medium.txt";
                break;
            case LOW:
                filename = "resources/base_items_low.txt";
                break;
            default:
                throw new IllegalArgumentException("Unknown risk level: " + riskLevel);
        }
        
        return loadItems(filename);
    }
    
    // Appends a new item to the specified file.
    public static void appendItemToFile(String filename, String itemName, double weight) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(String.format("%s;%.2f", itemName, weight));
            writer.newLine();
        }
    }
}
