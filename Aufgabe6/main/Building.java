package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Building {
    private String buildingName;
    private List<Office> offices;

    public Building(String name) {
        this.buildingName = name;
        this.offices = new ArrayList<>();
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void displayOffices() {
        System.out.println("All offices of the building: " + buildingName);
        for (Office office : offices) {
            System.out.println("\nOffice Number: " + office.getOfficeNumber());
            System.out.println("Total Area: " + office.getTotalArea());
            System.out.println("Average Room Area: " + office.getAverageRoomArea());
        }
    }

    public void deleteOffice(int officeNumber) {
        Office officeToDelete = null;
        for (Office office : offices) {
            if (office.getOfficeNumber() == officeNumber) {
                officeToDelete = office;
                break;
            }
        }

        if (officeToDelete != null) {
            offices.remove(officeToDelete);
            System.out.println("Office deleted with number: " + officeNumber);
        } else {
            System.out.println("Office not found with number: " + officeNumber);
        }
    }
}