package DockingSystem;

public class Port {
    
    private Dock[] docks;
    
    private Vessel[] vessels;
    
    private Docking[] activeDockings;
    
    public Port() {
    }// end constructor
    
    public Docking startDocking(Dock dock, Vesesl vessel, String timeAtDocking) {
        
    }
    
    public void endDocking() {
        
    }
    
   @Override
public String toString() {
    return "Port {" +
            "docks=" + java.util.Arrays.toString(docks) +
            ", vessels=" + java.util.Arrays.toString(vessels) +
            ", activeDockings=" + java.util.Arrays.toString(activeDockings) +
            '}';
}
    
}//end class
