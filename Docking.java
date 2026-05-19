package DockingSystem;

import java.time.LocalDate;

public class Docking {
    
    private Dock dock;
    
    private Vessel vessel;
    
    private LocalDate timeAtDocking;
    
    private LocalDate departureTime;
    
    public Docking(Dock dock, Vessel vessel) {
        
        this.dock = dock;
        this.vessel = vessel;
        this.timeAtDocking = LocalDate.now();
        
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
    public LocalDate getTimeAtDocking() {
        return timeAtDocking;
    }
    
    // DepartureTime Setter
    public void setDepartureTime(LocalDate departureTime) {
        this.departureTime = departureTime;
    }
    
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
