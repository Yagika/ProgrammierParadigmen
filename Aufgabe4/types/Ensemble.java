package types;

import java.util.Set;

public class Ensemble implements Entity{
    private Set<Entity> buildingsComplexes;
    private Set<Space> spaces;

    public Ensemble(Set<Entity> buildings) {
        this.buildingsComplexes = buildings;
    }

    /**
     * Postcondition:
     * - Returns the space that the ensemble surrounds, or null if non-existent.
     */
    public Set<Space> space() {
        return spaces;
    }

    /**
     * Postcondition:
     * - Returns all buildings and complexes in the ensemble.
     *
     * Client-controlled history-constraint:
     * - Before calling entities(), at least one building or complex must be added to the ensemble.
     */
    public Set<Entity> entities() {
        return buildingsComplexes;
    }

    /**
     * AddEntity
     * Postcondition:
     * - The given building or complex will be included in the ensemble after calling.
     *
     * @param building
     */
    public void addEntity(Building building) {
        buildingsComplexes.add(building);
    }
    public void addEntity(Complex complex) {
        buildingsComplexes.add(complex);
    }

    /**
     * RemoveEntity
     * Postcondition:
     * - The given building or complex won't be removed from the ensemble after calling.
     * - The removal of an Entity will remove all spaces associated with it.
     *
     * @param building
     */
    public void removeEntity(Building building) {
        buildingsComplexes.remove(building);
    }
    public void removeEntity(Complex complex) {
        buildingsComplexes.remove(complex);
    }

}
