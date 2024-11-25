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
public class Complex implements Entity{

    private Set<Building> buildings;
    private Set<Exterior> exteriorSpaces;
    public Complex(Set<Building> buildings) {
        this.buildings = buildings;
    }

    /**
     * @return A set of all buildings included in this complex.
     * Postcondition:
     * - Returns all buildings that have been added to the complex, that haven't been removed.
     */
    Set<Building> buildings() {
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
     void addEntity(Building building){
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
     void removeBuilding(Building building){
        if(buildings.size() > 2) buildings.remove(building);
    }

}
