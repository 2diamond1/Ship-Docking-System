package DockingSystem;

import java.time.LocalDate;

public class Vessel {
    
    private String name;
    
    private String vesselID;
    
    private String countryOfOrigin;
    
    private double length;
    
    private LocalDate arrivalTime;
    
    public static int numberOfVessels;
    
    public Vessel(String name, String vesselID, String countryOfOrigin, double length) {
        
        this.name = name;
        this.vesselID = vesselID;
        this.countryOfOrigin = countryOfOrigin;
        this.length = length;
        this.arrivalTime = LocalDate.now();
        numberOfVessels++;
        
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
    
    // Length Getter
    public double getLength() {
        return length;
    }
    
    // ArrivalTime Getter
    public LocalDate getArrivalTime() {
        return arrivalTime; 
    }
    
    protected void printDetails() {
        String details = """
        ----- VESSEL INFORMATION -----
        Name: %s    
        ID: %s
        Country of Origin: %s
        Length: %f
        Time of Arrival: %s                 
        """.formatted(name, vesselID, countryOfOrigin, length, arrivalTime);
        
        System.out.print(details);
    }//end printDetails
    
    @Override
    public String toString() {
        return name + " from " + countryOfOrigin + " (ID: " + vesselID + ")";
    }
    
}//end class
