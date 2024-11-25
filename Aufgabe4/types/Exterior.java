package types;

/**
 *
 * Invariant:
 * - An exterior must not be fully "umgeben von einer gebauedehuelle".
 */
public class Exterior implements Space {
    private String name;
    private double area;
    private String landscapeType;
    private boolean occupied;
    private boolean locked;

    private double maintenanceCost;

    public Exterior(String name, double area, String landscapeType) {
        this.name = name;
        this.area = area;
        this.landscapeType = landscapeType;
        this.occupied = false;
        this.locked = false;
        this.maintenanceCost = 0;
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
            System.out.println("Entering the exterior area: " + name);
            occupied = true;
        } else if (locked) {
            System.out.println("The exterior area " + name + " is locked!");
        } else {
            System.out.println("The exterior area " + name + " is already occupied!");
        }
    }

    @Override
    public void exit() {
        if (occupied) {
            System.out.println("Exiting the exterior area: " + name);
            occupied = false;
        } else {
            System.out.println("The exterior area " + name + " is not currently occupied!");
        }
    }

    @Override
    public Space escape() {
        System.out.println("Escape route through the exterior: " + name);
        return this;
    }

    @Override
    public Entity entity() {
        return null;
    }

    @Override
    public double calculateCost() {
        double baseCost = area * 5;
        if ("garden".equalsIgnoreCase(landscapeType)) {
            baseCost += 100;
        }
        return baseCost + maintenanceCost;
    }

    @Override
    public boolean isOccupied() {
        return occupied;
    }

import java.util.List;

public class Exterior implements Space{
    @Override
    public List<Space> spaces() {
        return null;
    }

    @Override
    public Entity entity() {
        return null;
    }

    @Override
    public Escape escape() {
        return null;
    }

    @Override
    public void remove() {

    }
}
