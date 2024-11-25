package types;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Represents an escape path for emergency situations, part of the building's circulation.
 */
public class Escape {

    private List<Circulation> circulationPath;
    private Space space;

    public Escape(List<Circulation> circulationPath) {
        this.circulationPath = circulationPath;
    }

    /**
     * Postcondition:
     * - The entity to which the escape path belongs.
     *
     * @return the space to which the escape path belongs.
     */
    public Space space(){
        return space;
    }

    /**
     * Postcondition:
     * - lift says whether the escape path may use the elevator.
     * - enter says whether the path goes into the building (true), or out of it.
     * - returns an iterator of Circulation Objects that represent the escape path.
     *
     * Invariant:
     * - The iterator has a maximum of 10 elements.
     * @param lift
     * @param enter
     * @return
     */
    public Iterator<Circulation> iterator(boolean lift, boolean enter) {
        return new Iterator<Circulation>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < circulationPath.size();
            }

            @Override
            public Circulation next() {
                return circulationPath.get(index++);
            }
        };
    }
}