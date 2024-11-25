import tests.OtherSubtypesTest;
import tests.SubtypesOfEntitiesTest;
import tests.SubtypesOfSpaceTest;

/**
 *
 * Subtype Description:
 *
 * - Space
 *      - Room subtype of space
 *          -Interior subtype of room
 *              -ServantSpace subtype of interior
 *              -ServedSpace subtype of interior
 *              -Lift subtype of interior
 *          -Exterior subtype of room
 *      - PublicRoad subtype of space
 *      - Circulation subtype of space
 *         - PureCirculation subtype of Circulation
 * - Entity
 *    - Building
 *    - Complex
 *    - Ensemble
 * - Escape
 *
 * TODO: circulation, escape
 * - Building, Ensemble and Complex are subtypes of entities as requested in the instructions.
 *
 * NO Subtypes:
 * - All subtypes of entities (Building, Ensemble, Complex) cannot be subtypes of Space, because spaces are not entities, and vice versa, as given in the instructions.
 * - Ensemble cannot be a subtype of Complex, because the TODO
 * - Escape cannot be a subtype of circulation, because TODO
 *
 * - Complex cannot be a subtype of Building, because the spaces() methods do not comply:
 *     the signatures match a subtype-relationship, but in a complex, only the exterior spaces in the complex (but not
 *     in a building) are returned, while in building, alle spaces included in the building are returned.
 * - Building cannot be a subtype of Complex, because the spaces() method in complex returns a set of exterior, while in building,
 *     the spaces() method return a set of space objects. Thus, the return type in the subtype would be a supertype of the return type in the supertype => no covariance.
 *
 *
 *
 *
 *
 */
public class Test {
    public static void main(String[] args) {
        SubtypesOfEntitiesTest.main(args);
        SubtypesOfSpaceTest.main(args);
        OtherSubtypesTest.main(args);
    }
}
