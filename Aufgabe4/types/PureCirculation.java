package types;

import java.util.Set;

/**
 * Invariant:
 * - spaces dedicated for moving around
 */
public class PureCirculation extends Circulation {

    public PureCirculation(Set<Space> connectedSpaces, Entity entity, Escape escape) {
        super(connectedSpaces, entity, escape);
    }
}
