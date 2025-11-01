package model;


public class VaccinationRecord {
    private String country;
    private String region;
    private String antigen;
    private int year;
    private double coverage;

    public VaccinationRecord(String country, String region, String antigen, int year, double coverage) {
        this.country = country;
        this.region = region;
        this.antigen = antigen;
        this.year = year;
        this.coverage = coverage;
    }
    public String getCountry() { 
        return country; 
    }
    public String getRegion() { 
        return region;
    }
    public String getAntigen() { 
        return antigen;
    }
    public int getYear() { 
        return year;
    }
    public double getCoverage() { 
        return coverage;
    }
}
