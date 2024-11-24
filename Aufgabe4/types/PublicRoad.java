package types;

import java.util.Set;

public class PublicRoad {

    private Set<Exterior> exteriorSpaces;

    public PublicRoad(Set<Exterior> exteriorSpaces) {
        this.exteriorSpaces = exteriorSpaces;
    }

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
