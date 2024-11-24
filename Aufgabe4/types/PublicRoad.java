package types;

public class PublicRoad extends Circulation implements Space {
    private String name;
    private double length;
    private String surfaceType;
    private boolean occupied;
    private boolean locked;

    private double maintenanceCost;

    public PublicRoad(String name, double length, String surfaceType) {
        this.name = name;
        this.length = length;
        this.surfaceType = surfaceType;
        this.occupied = false;
        this.locked = false;
        this.maintenanceCost = 200;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getArea() {
        return length * 5;
    }

    @Override
    public void enter() {
        if (!occupied && !locked) {
            System.out.println("Entering the public road: " + name);
            occupied = true;
        } else if (locked) {
            System.out.println("The public road " + name + " is locked!");
        } else {
            System.out.println("The public road " + name + " is currently occupied (traffic or maintenance).");
        }
    }

    @Override
    public void exit() {
        if (occupied) {
            System.out.println("Exiting the public road: " + name);
            occupied = false;
        } else {
            System.out.println("The public road " + name + " is not currently occupied!");
        }
    }

    @Override
    public Space escape() {
        System.out.println("Escape route via public road: " + name);
        return this;
    }

    @Override
    public Entity entity() {
        return null;
    }

    @Override
    public double calculateCost() {
        double baseCost = length * 10;
        if ("asphalt".equalsIgnoreCase(surfaceType)) {
            baseCost += 500;
        } else if ("concrete".equalsIgnoreCase(surfaceType)) {
            baseCost += 700;
        }
        return baseCost + maintenanceCost;
    }

    @Override
    public boolean isOccupied() {
        return occupied;
    }

    public void lock() {
        locked = true;
        System.out.println("The public road " + name + " is now locked.");
    }

    public void unlock() {
        locked = false;
        System.out.println("The public road " + name + " is now unlocked.");
    }

    public boolean isLocked() {
        return locked;
    }

    public void clean() {
        System.out.println("Cleaning the public road: " + name);
    }

    @Override
    public String getSpaceInfo() {
        return "Public Road: " + name + ", Length: " + length + " m, Surface Type: " + surfaceType + ", Occupied: " + occupied + ", Locked: " + locked;
    }

    @Override
    public String getSpaceType() {
        return "PublicRoad";
    }

    public void repair() {
        System.out.println("The public road " + name + " is being repaired.");
        maintenanceCost += 100;
    }
}
