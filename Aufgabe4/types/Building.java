package types;

import java.util.List;
import java.util.Set;

/**
 * Represents a building as a structure designed for human occupancy, is a Huelle. TODO
 *
 * Invariants:
 * - A building must contain at least one space.
 *
 * Client-controlled history-constraint:
 * - A space can only be removed if at least to spaces have been added before.
 * TODO: Building subtype of entity: what to do with addEntity?!!
 */
public class Building implements Entity{


    Set<Space> spaces;

    public Building(Set<Space> spaces) {
        this.spaces = spaces;
    }

    /**
     * @param space: the space to be added to this building.
     *
     * Postcondition:
     * - after adding the space, the space will be in the building
     */
    public void addSpace(Space space){
        spaces.add(space);
    }

    /**
     * @param space: the space to be removed from this building.
     * Precondition:
     * - space must be in the building already
     * Postcondition:
     * - after calling removeSpace, the space will be removed from this building
     */
    public void removeSpace(Space space){
        space.remove(space);
    }

    /**
     * @return A set of all spaces (interior and exterior) included in this building.
     * Postcondition:
     * - The returned set includes all interior and exterior spaces directly embedded in the building.
     */
    // returns all the interior and exterior spaces encapsulated by the building
    public Set<Space> spaces(){
        return spaces;
    };
}
