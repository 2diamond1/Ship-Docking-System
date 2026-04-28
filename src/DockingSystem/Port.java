package DockingSystem;

public class Port {
    
    private String portID;
    
    private Dock[] docks;
    
    private Vessel[] vessels;
    
    private Docking[] activeDockings;
    
    public Port(String portID) {
        this.portID = portID;
        this.docks = new Dock[10];
        this.vessels = new Vessel[50];
        this.activeDockings = new Docking[10];
    }// end constructor
    
    // PortID Getter
    public String getPortID() {
        return portID;
    }
    
    public Docking startDocking(Dock dock, Vessel vessel, String timeAtDocking) {
        
    }
    
    public void endDocking() {
        
    }
    
    public void printDetails() {
        String details = """
        ===== Port #%s =====
        Total Number of Docks: %s
        Total Number of Vessels: %s   
        """.formatted(portID, docks.length, vessels.length);
        
        System.out.println(details);
    }//end printDetails        
    
    @Override
    public String toString() {
        return "Port " + portID;
    }
    
}//end class
