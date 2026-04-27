package DockingSystem;

public class PassengerShip extends Vessel {
    
    private int passengerCapacity;
    
    public PassengerShip(String name, String vesselID, String countryOfOrigin, double length, String arrivalTime, int passengerCapacity) { 
        
        super(name, vesselID, countryOfOrigin, length, arrivalTime);
        this.passengerCapacity = passengerCapacity;
        
    }//end constructor

    @Override
public void printDetails() {
    super.printDetails(); 
    System.out.println("Passenger Capacity: " + passengerCapacity);
}
    
    // PassengerCapacity Getter
    public int getPassengerCapacity() {
        return passengerCapacity;
    }
    
   @Override
public String toString() {
    return super.toString() +
            ", Passenger Capacity: " + passengerCapacity;
}
    
}//end class
    
