package src.model;

/*
* Baby class representing a baby person.
*/
public class Baby extends Person {
    
    // Constructor
    public Baby(String name) {
        super(name);
    }
    
    // Gets the category of the person.
    @Override
    public String getCategory() {
        return "Baby";
    }
    
    // Gets the filename for personalized items for baby.
    @Override
    public String getItemsFileName() {
        return "resources/baby_items.txt";
    }
}
