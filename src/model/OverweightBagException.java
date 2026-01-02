package src.model;

/*
* OverweightBagException is thrown when an attempt is made to add an item to an EmergencyBag.
*/
public class OverweightBagException extends Exception {
    
    // Constructor
    public OverweightBagException(String message) {
        super(message);
    }
    
    // Constructor with cause
    public OverweightBagException(String message, Throwable cause) {
        super(message, cause);
    }
}
