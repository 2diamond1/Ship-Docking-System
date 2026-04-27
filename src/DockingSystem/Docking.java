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

    // dock Getter
    public Dock getDock() {
        return dock;
    }
    
    // vessel Getter
    public Vessel getVessel() {
        return vessel;
    }
    
    // TimeAtDocking Getter
    public String getTimeAtDocking() {
        return timeAtDocking;
    }
    
    public void endDocking() {
        dock.setOccupied(false);
        vessel = null;
        System.out.println("Dock " + dock.getDockID() + " is now vacant.");
    }//end endDocking
    
  @Override
public String toString() {
    return "Docking {" +
            "dock=" + dock +
            ", vessel=" + vessel +
            ", timeAtDocking='" + timeAtDocking + '\'' +
            '}';
}
    
}//end class
