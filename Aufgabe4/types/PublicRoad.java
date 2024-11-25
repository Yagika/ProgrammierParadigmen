package types;

import java.util.Set;

public class PublicRoad /*TODO implements Space (by definition in Space)*/{

    private Set<Exterior> exteriorSpaces;

    public PublicRoad(Set<Exterior> exteriorSpaces) {
        this.exteriorSpaces = exteriorSpaces;
    }

    /**
     * Postcondition:
     * - returns null.
     */
    /*@Override
    public Escape escape() {

    }*/

    /**
     * @return A set of exterior spaces connected by the public road.
     */
    public Set<Exterior> getExteriorSpaces() {
        return exteriorSpaces;
    }

    /**
     * Adds an exterior space connected to this public road.
     * @param exterior The exterior space to add.
     */
    public void addExteriorSpace(Exterior exterior) {
        exteriorSpaces.add(exterior);
    }
}
