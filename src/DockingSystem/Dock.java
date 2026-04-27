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
    
    // Technically: isOccupied Getter
    public boolean canDock(Vessel v) {
        if (!isOccupied)
            return true;
        else 
            return false;
    }//end canDock
    
    // isOccupied Setter
    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }
    
    public Docking startDocking(Vessel vessel, String timeAtDocking) {
        
    }
    
    public void endDocking() {
        
    }
    
    @Override
public String toString() {
    return "Dock {" +
            "dockID='" + dockID + '\'' +
            ", maxLength=" + maxLength +
            ", isOccupied=" + isOccupied +
            '}';
}
    
}//end class
