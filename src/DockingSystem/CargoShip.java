package DockingSystem;

public class CargoShip extends Vessel {
    
    private double cargoCapacity;
    
    public CargoShip(String name, String vesselID, String countryOfOrigin, double length, String arrivalTime, double cargoCapacity) { 
        
        super(name, vesselID, countryOfOrigin, length, arrivalTime);
        this.cargoCapacity = cargoCapacity;
        
    }//end constructor

    @Override
public void printDetails() {
    super.printDetails();
    System.out.println("Cargo Capacity: " + cargoCapacity);
}
    
    // CargoCapacity Getter
    public double getCargoCapacity() {
        return cargoCapacity;
    }
    
   @Override
public String toString() {
    return super.toString() +
            ", Cargo Capacity=" + cargoCapacity;
}
    
}//end class
