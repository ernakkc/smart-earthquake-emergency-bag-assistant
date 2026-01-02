package src.model;

import src.interfaces.Weighable;

/*
* Item class represents an item with a name and weight.
*/
public class Item implements Weighable {
    private String name;
    private double weight; // kilogram
    
    // Constructor
    public Item(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }
    
    // Getter for name
    public String getName() {
        return name;
    }
    
    // Implementation of getWeight from Weighable interface
    @Override
    public double getWeight() {
        return weight;
    }
    
    // toString method
    @Override
    public String toString() {
        return String.format("%s %.2f kg", name, weight);
    }
}
