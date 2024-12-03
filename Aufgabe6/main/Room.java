package main;

class Room {
    private String name;
    private double area;
    private int workPlaces;
    private boolean window;

    public Room(String name, double area, int workPlaces, boolean window) {
        this.name = name;
        this.area = area;
        this.workPlaces = workPlaces;
        this.window = window;
    }

    public double getArea() {
        return area;
    }

    public String getName() {
        return name;
    }

    public int getWorkPlaces() {
        return workPlaces;
    }

    public boolean hasWindow() {
        return window;
    }
}