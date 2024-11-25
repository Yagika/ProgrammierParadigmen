/**
 *
 * Subtype Description:
 * Complex is not a subtype of Entity, because the addEntity method in Complex requires an Object of type Building, which is a strengthened precondition to entity.
 *
 * A room cannot be a subtype of building because the building and the room are strictly separated in the given instruction.
 *
 *
 *
 * -Space
 *      -Room
 *          -Interior
 *              -ServantSpace
 *              -ServedSpace
 *              -Lift
 *          -Exterior
 *      -PublicRoad
 *
 *
 * NO Subtypes:
 *
 *
 */
public class Test {
    public static void main(String[] args) {
        System.out.println("hello world");
        // Building building = new Building();
        // Complex complex = new Complex();
        // PublicRoad publicRoad = new PublicRoad("Main Street", 100, "asphalt");
        // Space space = new Space();
    }
}
