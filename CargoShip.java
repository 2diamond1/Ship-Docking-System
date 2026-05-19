package DockingSystem;

public class CargoShip extends Vessel {
    
    private int cargoCapacity;
    private double cargoWeight;
    
    public CargoShip(String name, String vesselID, String countryOfOrigin, double length, int cargoCapacity, double cargoWeight) { 
        
        super(name, vesselID, countryOfOrigin, length);
        this.cargoCapacity = cargoCapacity;
        this.cargoWeight = cargoWeight;
        
    }//end constructor
    
    // CargoCapacity Getter
    public int getCargoCapacity() {
        return cargoCapacity;
    }
    
    // CargoWeight Getter
    public double getCargoWeight() {
        return cargoWeight;
    }    

    @Override
    public void printDetails() {
        super.printDetails();
        
        String details = """
        Type: Cargo Ship
        Capacity: %d                
        Weight: %f
        """.formatted(cargoCapacity, cargoWeight);
        
        System.out.println(details);
    }//end printDetails    
    
    @Override
    public String toString() {
        return "Cargo ship " + super.toString();
    }
    
}//end class
