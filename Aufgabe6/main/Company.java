package main;

class Company {
    private String companyName;
    private Building[] buildings;

    public Company(String name) {
        this.companyName = name;
        this.buildings = new Building[0];
    }

    public String getCompanyName() {
        return companyName;
    }

    public void addBuilding(Building building) {
        Building[] newBuildings = new Building[buildings.length + 1];
        System.arraycopy(buildings, 0, newBuildings, 0, buildings.length);
        newBuildings[buildings.length] = building;
        buildings = newBuildings;
    }

    public void displayBuildings() {
        for (Building building : buildings) {
            System.out.println("Building Name: " + building.getBuildingName());
            building.displayOffices();
        }
    }
}