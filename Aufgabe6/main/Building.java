package main;

class Building {
    private String buildingName;
    private Office[] offices;

    public Building(String name) {
        this.buildingName = name;
        this.offices = new Office[0];
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void addOffice(Office office) {
        Office[] newOffices = new Office[offices.length + 1];
        System.arraycopy(offices, 0, newOffices, 0, offices.length);
        newOffices[offices.length] = office;
        offices = newOffices;
    }

    public void displayOffices() {
        for (Office office : offices) {
            System.out.println("Office Number: " + office.getOfficeNumber());
            System.out.println("Total Area: " + office.getTotalArea());
            System.out.println("Average Room Area: " + office.getAverageRoomArea());
        }
    }
}