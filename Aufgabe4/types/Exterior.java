package types;
import java.util.Set;

/**
 *
 * Invariant:
 * - An exterior must not be fully "umgeben von einer gebauedehuelle".
 */
public class Exterior implements Space {

    private Set<Space> circulationPath;

    public Exterior(Set<Space> circulationPath) {
            this.circulationPath = circulationPath;
        }

        @Override
        public Set<Space> returnCirculationPath() {
            return circulationPath;
        }

        @Override
        public boolean isCirculation() {
            return !circulationPath.isEmpty();
        }
    }

