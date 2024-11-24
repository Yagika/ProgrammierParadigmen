package types;

/**
 * Invariant:
 * - A room "rundum durch eine Huelle abgeschlossen".
 * - Hat connectedRooms??
 */
public class Interior implements Space {
    private String name;
    private double area;
    private int numWindows;
    private int numDoors;
    private boolean occupied;
    private boolean locked;

    private double heatingCost;
    private double coolingCost;
    private double lightingCost;

    public Interior(String name, double area, boolean hasWindows, boolean hasDoor) {
        this.name = name;
        this.area = area;
        this.numWindows = numWindows;
        this.numDoors = numDoors;
        this.occupied = false;
        this.locked = false;
    }


    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getArea() {
        return area;
    }

    @Override
    public void enter() {
        if (!occupied && !locked) {
            System.out.println("Entering the room: " + name);
            occupied = true;
        } else if (locked) {
            System.out.println("The room " + name + " is locked.");
        } else {
            System.out.println("The room " + name + " is already occupied.");
        }
    }

    @Override
    public void exit() {
        if (occupied) {
            System.out.println("Exiting the room: " + name);
            occupied = false;
        } else {
            System.out.println("The room " + name + " is not occupied now.");
        }
    }

    @Override
    public Space escape() {
        if (numDoors > 0) {
            System.out.println("Escape from " + name);
        } else {
            System.out.println("Escape from " + name + " isn't possible.");
        }
        return this;
    }

    @Override
    public Entity entity() {
        return null;
    }

    @Override
    public double calculateCost() {
        double baseCost = area * 10;
        if (numWindows>0) {
            baseCost += 50;
        }
        if (numDoors>0) {
            baseCost += 20;
        }
        return baseCost + lightingCost + heatingCost + coolingCost;
    }

    @Override
    public boolean isOccupied() {
        return occupied;
    }

    @Override
    public void lock() {
        locked = true;
        System.out.println("The room " + name + " is now locked.");
    }

    @Override
    public void unlock() {
        locked = false;
        System.out.println("The room " + name + " is now unlocked.");
    }

    @Override
    public boolean isLocked() {
        return locked;
    }

    @Override
    public void clean() {
        System.out.println("Cleaning the room: " + name);
    }

    @Override
    public String getSpaceInfo() {
        return "Interior: " + name + ", Area: " + area + " m², Occupied: " + occupied;
    }

    @Override
    public String getSpaceType() {
        return "";
    }

    //    public String getSpaceType() {
//        if (this instanceof Room) {
//            return "Room";
//        } else if (this instanceof Lift) {
//            return "Lift";
//        } else {
//            return "Unknown Interior Type";
//        }
//    }
    public void setHeatingCost(double cost) {
        this.heatingCost = cost;
    }

    public void setCoolingCost(double cost) {
        this.coolingCost = cost;
    }

    public void setLightingCost(double cost) {
        this.lightingCost = cost;
    }
}
