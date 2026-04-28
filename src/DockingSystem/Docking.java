package DockingSystem;

public class Docking {
    
    private Dock dock;
    
    private Vessel vessel;
    
    private String timeAtDocking;
    
    public Docking(Dock dock, Vessel vessel, String timeAtDocking) {
        
        this.dock = dock;
        this.vessel = vessel;
        this.timeAtDocking = timeAtDocking;
        
    }//end constructor

    // Dock Getter
    public Dock getDock() {
        return dock;
    }
    
    // Vessel Getter
    public Vessel getVessel() {
        return vessel;
    }
    
    // TimeAtDocking Getter
    public String getTimeAtDocking() {
        return timeAtDocking;
    }
    
    // Finished this, need to copy it to other classes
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
        ===== DOCKING DETAILS =====
        Occupied Dock: %s
        Vessel Docked: %s   
        Time at Docking: %s
        """.formatted(dock, vessel, timeAtDocking);
        
        System.out.println(details);
    }//end printDetails    
    
    @Override
    public String toString() {
        return "Docking of " + vessel.getName() + " in Dock " + dock.getDockID();
    }
    
}//end class
