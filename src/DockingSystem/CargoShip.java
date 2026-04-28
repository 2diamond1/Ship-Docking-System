package DockingSystem;

public class CargoShip extends Vessel {
    
    private double cargoCapacity;
    
    public CargoShip(String name, String vesselID, String countryOfOrigin, double length, String arrivalTime, double cargoCapacity) { 
        
        super(name, vesselID, countryOfOrigin, length, arrivalTime);
        this.cargoCapacity = cargoCapacity;
        
    }//end constructor
    
    // CargoCapacity Getter
    public double getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        
        String details = """
        Type: Cargo Ship
        Capacity: %d                                 
        """.formatted(cargoCapacity);
        
        System.out.println(details);
    }//end printDetails    
    
    @Override
    public String toString() {
        return "cargo ship " + super.toString();
    }
    
}//end class
