package types;

/**
 * Invariant:
 * - Connected rooms are vertically.
 */
public class Lift extends Circulation implements Space {
    private String name;
    private int floors;
    private boolean isOccupied;
    private boolean locked;
    private boolean maintenanceMode;
    private double weightCapacity;
    private double height;

    private double maintenanceCost;

    public Lift(String name, int floors, double weightCapacity) {
        this.name = name;
        this.floors = floors;
        this.isOccupied = false;
        this.locked = false;
        this.maintenanceMode = false;
        this.maintenanceCost = 100;
        this.weightCapacity = weightCapacity;
        this.height = height;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getArea() {
        return 10;
    }

    @Override
    public void enter() {
        if (!isOccupied && !locked) {
            System.out.println("Entering the lift: " + name);
            isOccupied = true;
        } else if (locked) {
            System.out.println("The lift " + name + " is locked!");
        } else {
            System.out.println("The lift " + name + " is already occupied!");
        }
    }

    @Override
    public void exit() {
        if (isOccupied) {
            System.out.println("Exiting the lift: " + name);
            isOccupied = false;
        } else {
            System.out.println("The lift " + name + " is not currently occupied!");
        }
    }

    @Override
    public Space escape() {
        System.out.println("Lift cannot be used for escape. Evacuation must be done through other routes.");
        return null;
    }

    @Override
    public Entity entity() {
        return null;
    }

    @Override
    public double calculateCost() {
        return (floors * 30) + (weightCapacity * 0.1) + maintenanceCost;
    }

    @Override
    public boolean isOccupied() {
        return isOccupied;
    }

    public void lock() {
        locked = true;
        System.out.println("The lift " + name + " is now locked.");
    }

    public void unlock() {
        locked = false;
        System.out.println("The lift " + name + " is now unlocked.");
    }

    public boolean isLocked() {
        return locked;
    }

    public void startMaintenance() {
        maintenanceMode = true;
        System.out.println("The lift " + name + " is under maintenance.");
    }

    public void stopMaintenance() {
        maintenanceMode = false;
        System.out.println("The lift " + name + " has finished maintenance.");
    }

    public void clean() {
        System.out.println("The lift " + name + " is being cleaned.");
    }

    @Override
    public String getSpaceInfo() {
        return "Lift: " + name + ", Floors: " + floors + ", Max Load: " + weightCapacity + " kg, Occupied: " + isOccupied + ", Locked: " + locked + ", Maintenance: " + maintenanceMode;
    }

    @Override
    public String getSpaceType() {
        return "Lift";
    }
}
