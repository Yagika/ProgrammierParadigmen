package types;

import java.util.Set;

public class PublicRoad implements Space{

    /*not only exterior weil tür kann ja direkt auf die straße TODO Larissa*/
    private Set<Space> exteriorSpaces;

    public PublicRoad(Set<Space> exteriorSpaces) {
        this.exteriorSpaces = exteriorSpaces;
    }



    /**
     * Postcondition:
     * @return A set of exterior spaces connected by the public road.
     */
    public Set<Space> getExteriorSpaces() {
        return exteriorSpaces;
    }

    /**
     * Adds an exterior space connected to this public road.
     * @param exterior The exterior space to add.
     */
    public void addExteriorSpace(Exterior exterior) {
        exteriorSpaces.add(exterior);
    }

    /**
     *PostCondition:
     * - always returns null
     */
    @Override
    public Entity entity() {
        return null;
    }

    /**
     * Postcondition:
     * - returns null.
     */
    @Override
    public Escape escape() {
        return null;
    }

    /**
     * Postcondition:
     * - removes Space connected to Space
     */
    @Override
    public Set<Space> remove(Space space) {
        exteriorSpaces.remove(space);
        return exteriorSpaces;
    }
}
