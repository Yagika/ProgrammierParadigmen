package types;

import java.util.List;
import java.util.Set;

/**
 * Represents a complex, which is a set of interconnected buildings sharing circulation.
 *
 * Invariants:
 * - A complex contains a set of buildings.
 * - All spaces in the buildings of a complex have at least the same first element of Circulation in their circulation Path.
 * - A complex can contain exterior spaces.
 * - Exterior spaces in the complex must not belong to individual buildings.
 *
 * Server-controlled history-constraint:
 * - After adding at least two buildings to a complex, the complex must always contain at least two buildings.
 *
 * Client-controlled history-constraint:
 * - Before calling buildings() or calling spaces(), two buildings must be added to the complex.
 * - Before calling deleteBuildings(), three buildings must be added to the complex.
 *
 * Methods:
 * - buildings(): Returns all buildings in the complex.
 * - spaces(): Returns all exterior spaces not embedded in buildings.
 */
public class Complex{
    Set<Building> buildings;
    Set<Exterior> exteriors;
    //TODO: exteriors vom Typ Exterior statt Space?


    public Complex(Set<Building> buildings) {
        this.buildings = buildings;
    }

    /**
     * @return A set of all buildings included in this complex.
     * Postcondition:
     * - Returns all buildings that have been added to the complex, that haven't been removed.
     */
    public Set<Building> buildings(){
        return buildings;
    }

    /**
     * Postcondition:
     * - After adding a building, it must be included in the set of buildings/must be part of the complex.
     *
     * Precondition:
     * - Expects a building to be added to the complex.
     *
     * @param building: the building, complex or ensemble to be added to this entity.
     */
    public void addEntity(Building building) {
        buildings.add(building);
    }

    /**
     * Precondition:
     * - The building to be removed must be part of the complex.
     *
     * Invariante:
     * - the complex must contain more than two buildings to be considered a complex.
     *
     * Postcondition:
     * - Removes the building from the complex if the complex contains more than two buildings after removing.
     * @param building the building to be removed from the complex
     */
    public void removeBuilding(Building building) {
        if(buildings.size() > 2) buildings.remove(building);
    }

    /**
     * @return A set of all exterior spaces in this complex.
     * Postcondition:
     * - Returns all exterior spaces of the complex (that are not in a complex)
     * - Spaces can be null if there are no exterior spaces encapsulated by the complex
     */
    public Set<Exterior> spaces(){
        return exteriors;
    }
    //TODO: setter for exterior spaces??

    /**
     * Invariant:
     * - the exterior space must be encapsulated by the complex.
     * @param exterior: the exterior space that is encapsulated by the complex
     */
    public void addExteriorSpace(Exterior exterior) {
        exteriors.add(exterior);
    }
}
