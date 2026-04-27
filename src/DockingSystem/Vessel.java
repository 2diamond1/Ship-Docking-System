package DockingSystem;

public class Vessel {
    
    private String name;
    
    private String vesselID;
    
    private String countryOfOrigin;
    
    private double length;
    
    private String arrivalTime;

    static int numberOfVessels;
    
    public Vessel(String name, String vesselID, String countryOfOrigin, double length, String arrivalTime, int numberOfVessels) {
        
        this.name = name;
        this.vesselID = vesselID;
        this.countryOfOrigin = countryOfOrigin;
        this.length = length;
        this.arrivalTime = arrivalTime;
        this.numberOfVessels = numberOfVessels;
        
    }//end constructor

    public void printDetails() {
    System.out.println(
        "Name: " + name +
        ", ID: " + vesselID +
        ", Country: " + countryOfOrigin +
        ", Length: " + length +
        ", Arrival Time: " + arrivalTime +
        ",number of vessels" + numberOfVessels);
}
    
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
    
    // ArrivalTime Getter
    public String getArrivalTime() {
        return arrivalTime;
    }
    
   @Override
public String toString() {
    return "Vessel {" +
            "Name: " + name + '\'' +
            ", ID: " + vesselID + '\'' +
            ", Country: " + countryOfOrigin + '\'' +
            ", Length: " + length +
            ", ArrivalTime: " + arrivalTime + '\'' +
             ",number of vessels:"+ numberOfVessels + '\''+
             '}';
}
    
}//end class
