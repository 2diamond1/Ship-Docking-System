package DockingSystem;

import java.util.ArrayList;

import java.time.LocalDate;

public class Port {
    
    private String portID;
    
    private ArrayList<Dock> docks;
    
    private ArrayList<Vessel> vessels;
    
    private ArrayList<Docking> activeDockings;
    
    private ArrayList<Docking> terminatedDockings; 
    
    private ArrayList<Docking> dockingsHistory;
    
    public Port(String portID) {
        this.portID = portID;
        this.docks = new ArrayList<>();
        this.vessels = new ArrayList<>();
        this.activeDockings = new ArrayList<>();
        this.terminatedDockings = new ArrayList<>();
        this.dockingsHistory = new ArrayList<>();
    }// end constructor
    
    // PortID Getter
    public String getPortID() {
        return portID;
    }
    
    public void addDock(Dock dock) {
        docks.add(dock);
    }//end AddDock
    
    public void addVessel(Vessel vessel) {
        vessels.add(vessel);
    }//end AddVessel
    
    public void startDocking(Dock dock, Vessel vessel) {
        Docking docking = dock.startDocking(vessel);
        activeDockings.add(docking);
        dockingsHistory.add(docking);
    }//end startDocking
    
    public void endDocking(Dock dock) {
        if (!dock.isOccupied()) {
            System.out.println("Dock " + dock.getDockID() + " is already vacant.");
            return;
        }
        dock.endDocking();
        Docking docking = findDocking(dock);
        docking.setDepartureTime(LocalDate.now());
        activeDockings.remove(docking);
        terminatedDockings.add(docking);
    }//end endDocking
    
    private Docking findDocking(Dock dock) {
        for (Docking d : activeDockings) {
            if (d.getDock() == dock)
                return d;
        }
    return null;
    }//end findDocking
    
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
