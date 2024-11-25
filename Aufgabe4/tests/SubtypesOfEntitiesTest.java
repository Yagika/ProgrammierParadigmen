package tests;

import types.*;

public class SubtypesOfEntitiesTest {

    public static void main(String[] args) {
        Entity ensemble = new Ensemble(null);
        Entity building = new Building(null);
        Entity complex = new Complex(null);
        Entity entity = new Complex(null);
        //All the given classes can be subtypes of entity
        System.out.println("Subtypes of Entity are working");
    }
}
