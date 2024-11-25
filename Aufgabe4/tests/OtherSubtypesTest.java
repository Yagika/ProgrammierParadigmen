package tests;

import types.*;

public class OtherSubtypesTest {
    public static void main(String[] args) {
        Circulation circulation = new PureCirculation(null, null, null);
        //All the given classes can be subtypes of entity
        System.out.println("other Subtypes are working");
    }
}
