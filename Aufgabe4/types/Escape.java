package types;

import java.util.Set;

/**
 * Represents an escape path for emergency situations, part of the building's circulation.
 */
public class Escape implements Circulation {

    private Set<Space> circulationPath;

    public Escape(Set<Space> circulationPath) {
        this.circulationPath = circulationPath;
    }

    @Override
    public Set<Space> returnCirculationPath() {
        return circulationPath;
    }

    @Override
    public boolean isCirculation() {
        return true;
    }
}