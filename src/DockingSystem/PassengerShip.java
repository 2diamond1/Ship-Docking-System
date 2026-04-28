package DockingSystem;

public class PassengerShip extends Vessel {
    
    private int passengerCapacity;
    
    public PassengerShip(String name, String vesselID, String countryOfOrigin, double length, String arrivalTime, int passengerCapacity) { 
        
        super(name, vesselID, countryOfOrigin, length, arrivalTime);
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
        return "passenger ship " + super.toString();
    }
    
}//end class
    
