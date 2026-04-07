package DockingSystem;

public class Vessel {
    
    private String name;
    
    private String vesselID;
    
    private String countryOfOrigin;
    
    private double length;
    
    private String arrivalTime;
    
    public Vessel(String name, String vesselID, String countryOfOrigin, double length, String arrivalTime) {
        
        this.name = name;
        this.vesselID = vesselID;
        this.countryOfOrigin = countryOfOrigin;
        this.length = length;
        this.arrivalTime = arrivalTime;
        
    }//end constructor
    
    // Name Getter
    public String getName() {
        return name;
    }
    
    // VesselID Getter
    public String getVesselID() {
        return vesselID;
    }
    
    // CountryOfOrigin Getter
    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }
    
    // Legnth Getter
    public double getLength() {
        return length;
    }
    
    // ArrfivalTime Getter
    public String getArrivalTime() {
        return arrivalTime;
    }
    
    @Override
    public String toString() {
        return "Name: " + name + ", Vessel ID: " + vesselID + ", Country of Origin: " + countryOfOrigin + ", Length: " + length + ", Time of Arrival: " + arrivalTime;
    }
    
}//end class
