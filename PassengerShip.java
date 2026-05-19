package DockingSystem;

public class PassengerShip extends Vessel {
    
    private int passengerCapacity;
    
    public PassengerShip(String name, String vesselID, String countryOfOrigin, double length, int passengerCapacity) { 
        
        super(name, vesselID, countryOfOrigin, length);
        this.passengerCapacity = passengerCapacity;
        
    }//end constructor
    
    // PassengerCapacity Getter
    public int getPassengerCapacity() {
        return passengerCapacity;
    }
    
    @Override
    public void printDetails() {
        super.printDetails();
        
        String details = """
        Type: Passenger Ship
        Capacity: %d                                 
        """.formatted(passengerCapacity);
        
        System.out.println(details);
    }//end printDetails    
    
    @Override
    public String toString() {
        return "Passenger ship " + super.toString();
    }
    
}//end class
    
