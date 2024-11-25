package types;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a lift (elevator), which is a type of interior space and part of building circulation.
 * <p>
 * Invariants:
 * - Connected rooms are vertically.
 * - A lift must be part of a circulation system.
 * - A lift must connect at least two floors (spaces).
 */
public class Lift implements Space, Circulation {
    private String name;
    private double area;
    private Set<Space> circulationPath;
    private Set<Space> connectedFloors;

    public Lift(String name, double area, Set<Space> connectedFloors) {
        if (connectedFloors == null || connectedFloors.size() < 2) {
            throw new IllegalArgumentException("A lift must connect at least two floors.");
        }
        this.name = name;
        this.area = area;
        this.connectedFloors = connectedFloors;
        this.circulationPath = new HashSet<>();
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
    public Set<Space> returnCirculationPath() {
        return circulationPath;
    }

    @Override
    public boolean isCirculation() {
        return !circulationPath.isEmpty();
    }

    @Override
    public void addToCirculationPath(Space space) {
        circulationPath.add(space);
    }

    @Override
    public void removeFromCirculationPath(Space space) {
        circulationPath.remove(space);
    }

    public Set<Space> getConnectedFloors() {
        return connectedFloors;
    }

    public void addConnectedFloor(Space floor) {
        connectedFloors.add(floor);
    }
}
