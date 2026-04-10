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
    
    public boolean canDock(Vessel v) {
     
        if (!isOccupied)
            return true;
        else 
            return false;
        
    }
    
    public startDocking() {
        
    }
    
    public endDocking() {
        
    }
    
}