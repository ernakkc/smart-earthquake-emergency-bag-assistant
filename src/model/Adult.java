package src.model;

/*
* Adult class representing an adult person.
*/
public class Adult extends Person {
    
    // Constructor
    public Adult(String name) {
        super(name);
    }
    
    // Gets the category of the person
    @Override
    public String getCategory() {
        return "Adult";
    }
    
    // Gets the filename for personalized items for this person type
    @Override
    public String getItemsFileName() {
        return "resources/adult_items.txt";
    }
}
