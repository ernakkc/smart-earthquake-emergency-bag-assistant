package src.model;

/*
* Person class. Superclass for Adult, Baby, Elderly, and ChronicPatient.
*/
public abstract class Person {
    private String name;
    
    // Constructor
    public Person(String name) {
        this.name = name;
    }
    
    // Getter for name
    public String getName() {
        return name;
    }
    
    // Abstract method to get category
    public abstract String getCategory();
    
    // Abstract method to get items file name
    public abstract String getItemsFileName();
    
    // toString method
    @Override
    public String toString() {
        return String.format("%s (%s)", name, getCategory());
    }
}

