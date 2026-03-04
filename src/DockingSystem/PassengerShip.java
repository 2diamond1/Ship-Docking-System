package DockingSystem;

public class PassengerShip extends Vessel {
    
    Vessel hi = new Vessel("Hi", "9", "Vinland", 109.2);
    
    public PassengerShip(String name, String vesselID, String countryOfOrigin, double length) {
        super(name, vesselID, countryOfOrigin, length);
        
    }
    
}
