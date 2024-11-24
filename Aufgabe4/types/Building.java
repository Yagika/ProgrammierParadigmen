package types;

import java.util.List;
import java.util.Set;

/**
 * Represents a building as a structure designed for human occupancy.
 *
 * Invariants:
 * - A building consists of a set of spaces (interior and exterior).
 * - The set of spaces can only change explicitly (adding or removing spaces).
 *
 * Methods:
 * - spaces(): Returns all spaces (interior and exterior) associated with this building.
 */
public interface Building extends Entity{
    //Set<Space> spaces;

    /**
     * @return A set of all spaces (interior and exterior) included in this building.
     * Postcondition:
     * - The returned set includes all interior and exterior spaces directly embedded in the building.
     */
    // returns all the interior and exterior spaces encapsulated by the building
    public Set<Space> spaces();
}
