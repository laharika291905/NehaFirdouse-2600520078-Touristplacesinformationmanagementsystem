package com.touristmanagement;

import java.util.Scanner;

public class TouristMenu {

    Scanner sc = new Scanner(System.in);
    TouristManager manager = new TouristManager();

    public void showMenu() {

        int choice;

        do {
            System.out.println("\n===== TOURIST INFORMATION AND MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Tourist Place");
            System.out.println("2. Display All Tourist Places");
            System.out.println("3. Search Tourist Place");
            System.out.println("4. Delete Tourist Place");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Place ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Place Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Entry Fee: ");
                    double fee = sc.nextDouble();

                    manager.addTouristPlace(id, name, location, description, fee);
                    break;

                case 2:
                    manager.displayAllPlaces();
                    break;

                case 3:
                    System.out.print("Enter Place Name to Search: ");
                    String searchName = sc.nextLine();

                    manager.searchTouristPlace(searchName);
                    break;

                case 4:
                    System.out.print("Enter Place ID to Delete: ");
                    int deleteId = sc.nextInt();

                    manager.deleteTouristPlace(deleteId);
                    break;

                case 5:
                    System.out.println("Thank you for using Tourist Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);
    }
}
