package types;

import java.util.List;
import java.util.Set;

/**
 * Represents an escape path for emergency situations, part of the building's circulation.
 */
public class Escape {

    private List<Space> circulationPath;
    private Space space;

    public Escape(List<Space> circulationPath) {
        this.circulationPath = circulationPath;
    }


    public List<Space> returnCirculationPath() {
        return circulationPath;
    }

    public Space space(){
        return space;
    }
}