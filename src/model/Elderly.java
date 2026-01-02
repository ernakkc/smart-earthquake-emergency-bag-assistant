package src.model;

/*
* Elderly class representing an elderly family member.
*/
public class Elderly extends Person {
    
    // Constructor
    public Elderly(String name) {
        super(name);
    }
    
    // Gets the category of the person
    @Override
    public String getCategory() {
        return "Elderly";
    }
    
    // Gets the filename for personalized items for elderly.
    @Override
    public String getItemsFileName() {
        return "resources/elderly_items.txt";
    }
}
