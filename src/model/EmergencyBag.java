package src.model;

import java.util.ArrayList;
import java.util.List;

/*
* EmergencyBag class represents a bag that can hold items up to a maximum weight capacity.
 */
public class EmergencyBag {
    private List<Item> items;
    private double maxCapacity; // kilogram
    private double currentWeight; // kilogram
    
    // Constructor
    public EmergencyBag(double maxCapacity) {
        this.items = new ArrayList<>();
        this.maxCapacity = maxCapacity;
        this.currentWeight = 0.0;
    }
    
    // Method to add an item to the bag
    public void addItem(Item item) throws OverweightBagException {
        double newWeight = currentWeight + item.getWeight();
        
        if (newWeight > maxCapacity) {
            throw new OverweightBagException(
                String.format("Cannot add '%s' (%.2f kg). Would exceed capacity by %.2f kg.",
                    item.getName(), item.getWeight(), newWeight - maxCapacity)
            );
        }
        
        items.add(item);
        currentWeight = newWeight;
    }
    
    // Getter for items
    public List<Item> getItems() {
        return new ArrayList<>(items); // Return a copy to prevent external modification
    }
    
    // Getter for current weight
    public double getCurrentWeight() {
        return currentWeight;
    }
    
    // Getter for max capacity
    public double getMaxCapacity() {
        return maxCapacity;
    }
    
    // Method to check if the bag is within weight limit
    public boolean isWithinLimit() {
        return currentWeight <= maxCapacity;
    }
    
    // Method to get remaining capacity
    public double getRemainingCapacity() {
        return maxCapacity - currentWeight;
    }
}
