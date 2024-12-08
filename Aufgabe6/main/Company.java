package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Company {
    private String companyName;
    private List<Building> buildings;

    public Company(String name) {
        this.companyName = name;
        this.buildings = new ArrayList<>();
    }

    public String getCompanyName() {
        return companyName;
    }

    public void addBuilding(Building building) {
        buildings.add(building);
    }

    public void deleteBuilding(Building building) {
        if(buildings.contains(building)){
            buildings.remove(building);
        }else{
            System.out.println("Building not found.");
        }
    }
    public void displayBuildings() {
        for (Building building : buildings) {
            System.out.println("Building Name: " + building.getBuildingName());
            building.displayOffices();
        }
    }

}