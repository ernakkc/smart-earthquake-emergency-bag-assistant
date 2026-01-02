package src.model;

// ChronicPatient class represents a family member with chronic health conditions.
public class ChronicPatient extends Person {
    
    // Constructor
    public ChronicPatient(String name) {
        super(name);
    }
    
    // Gets the category of the person.
    @Override
    public String getCategory() {
        return "Chronic Patient";
    }
    
    // Gets the filename for personalized items for chronic patient.
    @Override
    public String getItemsFileName() {
        return "resources/chronic_items.txt";
    }
}
