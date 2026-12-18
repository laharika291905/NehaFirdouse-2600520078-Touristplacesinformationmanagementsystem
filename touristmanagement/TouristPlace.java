package com.touristmanagement;

public class TouristPlace {
    private int placeId;
    private String placeName;
    private String location;
    private String description;
    private double entryFee;

    public TouristPlace(int placeId, String placeName, String location,
                        String description, double entryFee) {
        this.placeId = placeId;
        this.placeName = placeName;
        this.location = location;
        this.description = description;
        this.entryFee = entryFee;
    }

    public int getPlaceId() {
        return placeId;
    }

    public String getPlaceName() {
        return placeName;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public double getEntryFee() {
        return entryFee;
    }

    public void displayDetails() {
        System.out.println("Place ID: " + placeId);
        System.out.println("Place Name: " + placeName);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
        System.out.println("Entry Fee: Rs. " + entryFee);
        System.out.println("----------------------------");
    }
}