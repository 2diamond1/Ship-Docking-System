package DockingSystem;

public class Dock {
    
    private String dockID;
    
    private double maxLength;
            
    private boolean isOccupied;
    
    public Dock(String dockID, double maxLength) {
        
        this.dockID = dockID;
        this.maxLength = maxLength;
        
    }//end constructor
    
    // DockID Getter
    public String getDockID() {
        return dockID;
    }
    
    // MaxLength Getter
    public double getMaxLength() {
        return maxLength;
    }
    
    // isOccupied Getter
    public boolean isOccupied() {
        return isOccupied;
    }   
    
    // isOccupied Setter
    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }
    
    Docking startDocking(Vessel vessel) {
        if (isOccupied) {
            System.out.println("Dock " + dockID + " is already occupied.");
            return null;
        }
        isOccupied = true;
        return new Docking(this, vessel);
    }//end startDocking

    void endDocking() {
        if (!isOccupied) {
            System.out.println("Dock " + dockID + " is already vacant.");
            return;
        }
        isOccupied = false;
    }//end endDocking
    
    public void printDetails() {
        String details = """
        ===== DOCK SPECIFICATIONS =====
        ID: %s
        Maximum Length: %f   
        Is Occupied? %b
        """.formatted(dockID, maxLength, isOccupied);
        
        System.out.println(details);
    }//end printDetails
    
    @Override
    public String toString() {
        return "Dock " + dockID;
    }
    
}//end class