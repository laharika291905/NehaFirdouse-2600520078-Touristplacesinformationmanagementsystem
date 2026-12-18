package com.touristmanagement;

public class Note {
    TouristPlace data;
    Note next;

    public Note(TouristPlace data) {
        this.data = data;
        this.next = null;
    }
}