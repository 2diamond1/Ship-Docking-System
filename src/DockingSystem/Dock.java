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
    public boolean getOccupied() {
        return isOccupied;
    }
    
    // Not sure if necessaru - will see when we write the code
    public boolean canDock(Vessel vessel) {
        if (!isOccupied)
            return true;
        else 
            return false;
    }//end canDock
    
    // isOccupied Setter
    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }
    
    
    // IN PROGRESS - this is a mess.. not the code (it is incomplete), but the logic. 
    // Should this even be here? What parameters should it have? I don't know.
    public Docking startDocking(Vessel vessel, String timeAtDocking) {
    if (!isOccupied) {
        isOccupied = true;
        return startDocking(vessel, timeAtDocking);
    } else {
            System.out.println("Dock is occupied.");
            return null;
        }
    }
    
    // Finished this in Docking, need to check if it works here or if it should even be here at all
    public void endDocking(Dock dock) {
        if (dock.getOccupied()) {
            vessel = null;            
            dock.setOccupied(false);    
            System.out.println("Dock " + dock.getDockID() + " is now vacant.");
        } else { 
            System.out.println("Dock is already vacant.");
        }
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