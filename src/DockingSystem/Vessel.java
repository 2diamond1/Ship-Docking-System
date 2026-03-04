package DockingSystem;

public class Vessel {
    
    private String name;
    
    private String vesselID;
    
    private String countryOfOrigin;
    
    private double length;
    
    public Vessel (String name, String vesselID, String countryOfOrigin, double length) {
        
        this.name = name;
        this.vesselID = vesselID;
        this.countryOfOrigin = countryOfOrigin;
        this.length = length;
        
    }//end constructor
    
    
    
    // Name Getter
    public String getName () {
        return name;
    }
    
    // Name Setter
    public void setName(String name) {
        this.name = name;
    }//end
    
    
    
    // VesselID Getter
    public String getVesselID () {
        return vesselID;
    }
    
    // VesselID Setter
    public void setVesselID(String vesselID) {
        this.vesselID = vesselID;
    }//end
    
    
    
    // CountryOfOrigin Getter
    public String getCountryOfOrigin () {
        return countryOfOrigin;
    }
    
    // CountryOfOrigin Setter
    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }//end
    
    
    
    // Legnth Getter
    public double getLength () {
        return length;
    }
    
    // Length Setter
    public void setLength(double length) {
        this.length = length;
    }//end
    
}//end class
