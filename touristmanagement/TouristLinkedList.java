package com.touristmanagement;

public class TouristLinkedList {

    Note head;

    // Add tourist place
    public void addPlace(TouristPlace place) {
        Note newNote = new Note(place);

        if (head == null) {
            head = newNote;
        } else {
            Note temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNote;
        }

        System.out.println("Tourist place added successfully!");
    }

    // Display all tourist places
    public void displayPlaces() {
        if (head == null) {
            System.out.println("No tourist places available.");
            return;
        }

        Note temp = head;

        while (temp != null) {
            temp.data.displayDetails();
            temp = temp.next;
        }
    }

    // Search tourist place
    public void searchPlace(String name) {
        Note temp = head;

        while (temp != null) {
            if (temp.data.getPlaceName().equalsIgnoreCase(name)) {
                System.out.println("Tourist place found!");
                temp.data.displayDetails();
                return;
            }

            temp = temp.next;
        }

        System.out.println("Tourist place not found.");
    }

    // Delete tourist place
    public void deletePlace(int id) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        if (head.data.getPlaceId() == id) {
            head = head.next;
            System.out.println("Tourist place deleted successfully!");
            return;
        }

        Note temp = head;

        while (temp.next != null) {
            if (temp.next.data.getPlaceId() == id) {
                temp.next = temp.next.next;
                System.out.println("Tourist place deleted successfully!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Tourist place not found.");
    }
}