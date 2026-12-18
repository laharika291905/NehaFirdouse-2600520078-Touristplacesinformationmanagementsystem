package com.touristmanagement;

public class TouristManager {

    TouristLinkedList list = new TouristLinkedList();

    // Add tourist destination
    public void addTouristPlace(int id, String name, String location,
                               String description, double fee) {

        TouristPlace place = new TouristPlace(
            id, name, location, description, fee
        );

        list.addPlace(place);
    }

    // Display all destinations
    public void displayAllPlaces() {
        list.displayPlaces();
    }

    // Search destination
    public void searchTouristPlace(String name) {
        list.searchPlace(name);
    }

    // Delete destination
    public void deleteTouristPlace(int id) {
        list.deletePlace(id);
    }
}