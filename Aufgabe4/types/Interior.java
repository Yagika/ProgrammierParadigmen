package types;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents an interior space inside a building.
 *
 * Invariants:
 * - A room "rundum durch eine Huelle abgeschlossen".
 * - Hat connectedRooms??
 * - An interior must be part of a building.
 */
public class Interior implements Space {
    private String name;
    private double area;
    private Set<Space> circulationPath;

    public Interior(String name, double area) {
        this.name = name;
        this.area = area;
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
}
